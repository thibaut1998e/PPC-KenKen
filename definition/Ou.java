package definition;

import java.util.ArrayList;

// représente la contrainte c1 ou c2 ou ... ou cn, où c1, .. cn sont des contraintes
public class Ou implements Constraint {
	private ArrayList<Constraint> cons;
	
	
	public Ou(ArrayList<Constraint> cons) {
		
		this.cons = cons;
	}
	public Ou() {
		this.cons = new ArrayList<Constraint>();
	}
	public Ou(Constraint c1, Constraint c2) {
		this.cons = new ArrayList<Constraint>();
		cons.add(c1); cons.add(c2);
		
	}
	
	public void addConstraint(Constraint c) {
		cons.add(c);
	}

	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		ArrayList<Variable> vars = new ArrayList<Variable>();
		for (Constraint c : cons) {
			for (Variable v1: c.getVars()) {
				boolean b = true; //b = true ssi v n'est pas encore dans vars
				for (Variable v2: vars) {
					if (v2.equals(v1)) {
						b = false;
					}
				}
				if (b) {
					vars.add(v1);
				}
			}
		}
		
		Variable[] vars2 = new Variable[vars.size()];
		for (int i=0; i<vars.size(); i++) {
			vars2[i] = vars.get(i);
		}
		return vars2;
	}

	
	

	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		int i=0; //compte les contraintes consistantes 
		int j=0; // repère la position de la dernière contrainte consistante
		
		for (int k=0;k<cons.size();k++) {
			if (cons.get(k).isConsistant()) {
				i++;
				j=k;
			}
		}
		if (i<=1) {
			Constraint c = cons.get(j); 
			c.filtrer(csp);
			
			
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
