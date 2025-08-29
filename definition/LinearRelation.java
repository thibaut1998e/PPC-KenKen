package definition;

public class LinearRelation implements Constraint {
	protected Variable[] vars;
	private int[] coefs;
	public int c;
	// vars = [v0,v1,...,vn]
	// coefs = [a0,a1,...., an]
	// la contrainte est aov0 + a1v1+...+anvn = c
	
	
	
	public LinearRelation(Variable[] vars, int[] coefs, int c) {
		this.vars=vars;
		this.coefs=coefs;
		this.c = c;
	}
	
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		return this.vars;
	}
	

	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		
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
