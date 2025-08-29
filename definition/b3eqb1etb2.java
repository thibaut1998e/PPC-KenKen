package definition;

import java.util.ArrayList;

import search.Anticipation;

//contrainte b3 <=> b1 et b2 
public class b3eqb1etb2 implements Constraint{
	private BooleanVar b1;
	private BooleanVar b2;
	private BooleanVar b3;
	
	
	public b3eqb1etb2(BooleanVar b1, BooleanVar b2, BooleanVar b3) {
		// si au moins une des variables n'est pas booleanne on retorne une erreur
		
		this.b1 = b1;
		this.b2 = b2;
		this.b3 = b3;
	}

	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[3]; vars[0]=b1; vars[1]=b2; vars[2]=b3; return vars;
	}

	
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		
		boolean bool1=false; boolean bool2 = false; boolean bool3 = false;
		if (b1.isInstantiated()) {
			// b1=0
			if (!b1.get()) {				
				if (b3.contains(1)) {
					b3.remValue(1);
					bool3 = true;
					ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(b1);
					Anticipation.StockerEvenements(b3, this, "BS", cause);
				}
				
			}
			//b1=1
			else {
				if (b2.isInstantiated()) {
					if (!b2.get()) {
						if (b3.contains(1)) {
							b3.remValue(1);
							bool3 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(b2);
							Anticipation.StockerEvenements(b3, this, "BS", cause);
						}
					}
					else {
						if (b3.contains(0)){
							b3.remValue(0);
							bool3 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(b2); cause.add(b1);
							Anticipation.StockerEvenements(b3, this, "BS", cause);
						}
					}
				}
				if (b3.isInstantiated()) {
					if (!b3.get()) {
						if (b2.contains(1)) {
							b2.remValue(1);
							bool2 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>(); cause.add(b1); cause.add(b3);
							Anticipation.StockerEvenements(b2, this, "BS", cause);
						}
					}
					else {
						if (b2.contains(0)) {
							b2.remValue(0);
							bool2 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>();  cause.add(b3);
							Anticipation.StockerEvenements(b2, this, "BS", cause);
						}
					}
				}
			}
		}
		
		if (b2.isInstantiated()) {
			// b2=0
			if (!b2.get()) {				
				if (b3.contains(1)) {
					b3.remValue(1);
					bool3 = true;
					ArrayList<Variable> cause = new ArrayList<Variable>();  cause.add(b2);
					Anticipation.StockerEvenements(b3, this, "BS", cause);
				}
				
			}
			//b2=1
			else {
				if (b1.isInstantiated()) {
					if (!b1.get()) {
						if (b3.contains(1)) {
							b3.remValue(1);
							bool3 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>();  cause.add(b1);
							Anticipation.StockerEvenements(b3, this, "BS", cause);
							
						}
					}
					
				}
				if (b3.isInstantiated()) {
					if (!b3.get()) {
						if (b1.contains(1)) {
							b1.remValue(1);
							bool1 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>();  cause.add(b2); cause.add(b3);
							Anticipation.StockerEvenements(b1, this, "BS", cause);
						}
					}
					else {
						if (b1.contains(0)) {
							b1.remValue(0);
							bool1 = true;
							ArrayList<Variable> cause = new ArrayList<Variable>();  cause.add(b3);
							Anticipation.StockerEvenements(b1, this, "BS", cause);
						}
					}
				}
			}
			
			
		}
		
		
		
		if (bool1) {
			csp.propager(b1, this);
		}
		if (bool2) {
			csp.propager(b2, this);
		}
		if (bool3) {
			csp.propager(b3, this);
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
