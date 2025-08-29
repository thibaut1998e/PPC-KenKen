package definition;

import search.Anticipation;

public class Division implements Constraint {
	// représente la contrainte c = v1/v2, "/" étant la division normale (pas la division entière), donc nécessairement c divise v1, si
	// v2 est instanciée, alors v1 = c*v2, si v1 est instanciée v2 = v1/c, en filtrant initialement v1 pour qu'il garde que les multiples de c
	public Variable v1;
	public Variable v2;
	public int c;
	public String operateur; // opérateur est  - ou /
	
	
	public Division(Variable v1, Variable v2, int c, String operateur) {
		super();
		this.v1 = v1;
		this.v2 = v2;
		this.c = c;
		this.operateur = operateur;
	}
	
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[2]; vars[0] = v1; vars[1]=v2;
		return vars;
	}
	
	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		
		boolean b1 = false; boolean b2 = false;
		DomainBitSet dom1 = (DomainBitSet) v1.getDomain().clone();
		java.util.BitSet bs1 = dom1.getValues();
		DomainBitSet dom2 = (DomainBitSet) v2.getDomain().clone();
		java.util.BitSet bs2 = dom2.getValues();
		for (int i = bs1.nextSetBit(0);i>=0;i=bs1.nextSetBit(i+1)) {
			boolean b = false;
			for (int j = bs2.nextSetBit(0);j>=0;j = bs2.nextSetBit(j+1)) {
				if (operateur.equals("/")) {
					if ( ((float)i)/ ((float)j) == (float) c) {
						b = true;
					}
				}
				if (operateur.equals("-")) {
					if ( i-j ==  c) {
						b = true;
					}
				}
				
				
			}
			if (!b) {
				b1 = true;
				v1.remValue(i);
			}
		}
		for (int j = bs2.nextSetBit(0);j>=0;j=bs2.nextSetBit(j+1)) {
			boolean b = false;
			for (int i = bs1.nextSetBit(0);i>=0;i=bs1.nextSetBit(i+1)) {
				if (operateur.equals("/")) {
					if ( ((float)i)/ ((float)j) == (float) c) {
						b = true;
					}
				}
				if (operateur.equals("-")) {
					if ( i-j ==  c) {
						b = true;
					}
				}
				
				
			}
			if (!b) {
				b2 = true;
				v2.remValue(j);
			}
		}
		
		
		if (b1) {
			csp.propager(v1, this);
		}
		if (b2) {
			csp.propager(v2, this);
		}
		
		
	
	}
	
	@Override
	public boolean isConsistant() {
		// TODO Auto-generated method stub
		DomainBitSet dom1 = (DomainBitSet) v1.getDomain().clone();
		java.util.BitSet bs1 = dom1.getValues();
		DomainBitSet dom2 = (DomainBitSet) v2.getDomain().clone();
		java.util.BitSet bs2 = dom2.getValues();
		for (int i = bs1.nextSetBit(0);i>=0;i=bs1.nextSetBit(i+1)) {
			
			for (int j = bs2.nextSetBit(0);j>=0;j = bs2.nextSetBit(j+1)) {
				if (operateur.equals("/")) {
					if ( ((float)i)/ ((float)j) == (float) c) {
						return true;
					}
				}
				if (operateur.equals("-")) {
					if ( i-j ==  c) {
						return true;
					}
				}
				
				
			}
			
		}
		
		return false;
	}
	@Override
	public SignedClause explain(evenement ev) {
		// TODO Auto-generated method stub
		return null;
	}
	// retourne vrai ssi b est un multiple de a
	public static boolean multipleOf(int a, int b) {
		float a0 = (float) a; float b0 = (float) b;
		return b0/a0 == (int) (b0/a0);
	}
	
	public static void main(String[] args) {
		Variable v1 = new Variable("v1", 1, 12, 1000); Variable v2 = new Variable("v2", 2, 12, 1000); 
		Division c1 = new Division(v1,v2,4,"-"); 
		Division c2 = new Division(v2,v1,2,"/");
		Csp csp = new Csp();
		Ou ou = new Ou(c1,c2); csp.addConstraint(ou);
		//Product p = new Product(v1,v2,837); csp.addConstraint(p); 
		
		Sum s = new Sum(v1,v2,336); csp.addConstraint(s);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
	}

	

	
}
