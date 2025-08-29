package Tests;

import java.util.ArrayList;

import definition.Constraint;
import definition.ConstraintElementaire;
import definition.Csp;
import definition.Variable;
import definition.evenement;
import search.Anticipation;

public class test2 {
	public static void main(String[] args) {
		Variable v1 = new Variable("v1",1,2,6);
		Variable v2 = new Variable("v2",2,1,8);
		Variable v3 = new Variable("v3",3,4,12);
		Constraint cons1 = new ConstraintElementaire(v2,"<=",v1);
		Constraint cons2 = new ConstraintElementaire(v3,"<=",v2);
		ArrayList<Constraint> cons = new ArrayList<Constraint>(); cons.add(cons1); cons.add(cons2);
		ArrayList<Variable> vars = new ArrayList<Variable>(); vars.add(v1); vars.add(v2); vars.add(v3);
		Csp csp = new Csp(vars, cons);
		Anticipation.anticipation(csp, true, false);
		System.out.println(Anticipation.nbSol);
		System.out.println(Anticipation.j);
		
		for (evenement ev:Anticipation.evenements) {
			System.out.println(ev);
		}
		for (Constraint c:csp.getConstraints()) {
			System.out.println(c);
		}
		
		
	}
}
