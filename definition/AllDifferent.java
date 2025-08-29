package definition;

public class AllDifferent implements Constraint {
	private Variable[] vars;
	
	public AllDifferent(Variable[] vars) {
		this.vars = vars;
	}
	public AllDifferent(Variable var1, Variable var2) {
		Variable[] vars = new Variable[2];
		vars[0] = var1; vars[1] = var2;
		this.vars = vars;
	}
	
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		return vars;
	}

	

	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		for (int i=0;i<vars.length;i++) {
			if (vars[i].getDomainSize()==1) {
				for (int j=0;j<vars.length;j++) {
					if (i!=j && vars[j].contains(vars[i].getValue())) {
						vars[j].remValue(vars[i].getValue());
						csp.propager(vars[j],this);
					}
				}
			}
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
