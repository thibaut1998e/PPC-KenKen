package definition;

import java.util.ArrayList;

import search.Anticipation;

public class XplusYinfZplusC implements Constraint{
	//classe de la contrainte X+Y < Z+c (comme son nom l'indique)
	private Variable x;
	private Variable y;
	private Variable z;
	private int c;
	
	public XplusYinfZplusC(Variable x, Variable y, Variable z, int c) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.c = c;
	}
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[3]; vars[0]=x; vars[1]=y; vars[2]=z; return vars;
	}

	

	@Override
	// le filtrage donne : z > min(x) + min(y) + c (evenement BI)
	// y < max(z) - min(x) + c (BS)
	// x < max(z) - min(y) + c (BS)
	
	public void filtrer(Csp csp) {
		
		DomainBitSet domX = (DomainBitSet) this.x.getDomain().clone();
		DomainBitSet domY = (DomainBitSet) y.getDomain().clone();
		DomainBitSet domZ = (DomainBitSet) z.getDomain().clone();
		java.util.BitSet bsX = domX.getValues();
		java.util.BitSet bsY = domY.getValues();
		java.util.BitSet bsZ = domZ.getValues();
		boolean bz = false; boolean by = false; boolean bx = false;  // = true ssi resp z,y,x est modifiée par filtrage
		// on filtre d'abord z
		for (int i = bsZ.nextSetBit(0); i>=0; i = bsZ.nextSetBit(i+1)) {
			if (i<=x.getInf()+y.getInf()-c) {
				this.z.remValue(i);
				bz = true;
			}
		}
		
		if (bz) {
			ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(x); cause.add(y);
			Anticipation.StockerEvenements(z,this,"BI",cause);
		}
		// on continue le filtrage des autres variables uniquement si domz != vide, sino il y a conflit : pas besoin 
		// de continuer
		if (z.getDomainSize()!=0) {
			// on filtre X
			for (int i = bsX.nextSetBit(0); i>=0; i = bsX.nextSetBit(i+1)) {
				if (i>=z.getSup()-y.getInf()+c) {
					x.remValue(i);
					bx = true;
				}
			}
			if (bx) {
				ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(y); cause.add(z);
				Anticipation.StockerEvenements(x,this,"BS",cause);
			}
			
			if (x.getDomainSize()!=0) {
				// on filtre y
				for (int i = bsY.nextSetBit(0); i>=0; i = bsY.nextSetBit(i+1)) {
					if (i>=z.getSup()-x.getInf()+c) {
						y.remValue(i);
						by = true;
					}
				}
				if (by) {
					ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(x); cause.add(z);
					Anticipation.StockerEvenements(y,this,"BS",cause);
				}
			}
		}
		
		if (bx) {
			csp.propager(x,this);
		}
		if (by) {
			csp.propager(y,this);
		}
		if (bz) {
			csp.propager(z,this);
		}
		
		
		
		
	}

	

	@Override
	public boolean isConsistant() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public SignedClause explain(evenement ev) {
		// TODO Auto-generated method stub
		return null;
	}

}
