package Tests;

import java.util.ArrayList;

import definition.AllDifferent;
import definition.Constraint;
import definition.ConstraintElementaire;
import definition.Csp;
import definition.Variable;
import search.Anticipation;

public class Problemes {
	public static void main(String[] args) {
		//resolutionPb(8);
		// 5 : 100 solutions 159 noeuds
		//6 1020 solutions 1407 noeuds
		// 7 6460 8386
		// 8 30148 
		circuitsInterieurs(500);
		
	}
	
	public static void resolutionPb(int valMax) {
		ArrayList<Variable> vars = new ArrayList<Variable>();
		ArrayList<Constraint> cons = new ArrayList<Constraint>();
		for (int i=0;i<10;i++) {
			vars.add(new Variable("v"+i, i, 1, valMax));
		}
		ConstraintElementaire c1 = new ConstraintElementaire(vars.get(0), "<", vars.get(5));
		ConstraintElementaire c2 = new ConstraintElementaire(vars.get(0), "<=", vars.get(6));
		ConstraintElementaire c3 = new ConstraintElementaire(vars.get(7), "<", vars.get(0));
		ConstraintElementaire c4 = new ConstraintElementaire(vars.get(1), "<=", vars.get(6));
		ConstraintElementaire c5 = new ConstraintElementaire(vars.get(2), "<", vars.get(3));
		AllDifferent c6 = new AllDifferent(vars.get(2), vars.get(4));
		
		ConstraintElementaire c7 = new ConstraintElementaire(vars.get(8), "<=", vars.get(3));
		ConstraintElementaire c8 = new ConstraintElementaire(vars.get(4), "<=", vars.get(6));
		AllDifferent c9 = new AllDifferent(vars.get(4), vars.get(7));
		AllDifferent c10 = new AllDifferent(vars.get(4), vars.get(9));
		
		ConstraintElementaire c11 = new ConstraintElementaire(vars.get(5), "<=", vars.get(9));
		ConstraintElementaire c12 = new ConstraintElementaire(vars.get(6), "<", vars.get(8));
		ConstraintElementaire c13 = new ConstraintElementaire(vars.get(6), "<", vars.get(9));
		ConstraintElementaire c14 = new ConstraintElementaire(vars.get(7), "<", vars.get(9));
		ConstraintElementaire c15 = new ConstraintElementaire(vars.get(9), "<", vars.get(8));
		cons.add(c1); cons.add(c2);cons.add(c3);cons.add(c4);cons.add(c5);cons.add(c6);cons.add(c7);cons.add(c8);
		cons.add(c9);cons.add(c10);cons.add(c11);cons.add(c12);cons.add(c13);cons.add(c14);cons.add(c15);
		Csp csp = new Csp(vars, cons);
		
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
		
		
		
	}
	public static void circuitsInterieurs(int n) {
		ArrayList<Variable>  vars = new ArrayList<Variable>();
		ArrayList<Constraint> contraintes = new ArrayList<Constraint>();
		for (int i=0; i<n; i++) {
			Variable v = new Variable("v"+i, i, 1, 10);
			vars.add(v);
		}
		for (int i=1; i<n; i++) {
			ConstraintElementaire cons = new ConstraintElementaire(vars.get(i-1),"<=" ,vars.get(i)); 
			contraintes.add(cons);
		}
		contraintes.add(new ConstraintElementaire(vars.get(n-1),"<=" ,vars.get(0)));
		//AllDifferent c = new AllDifferent(vars.get(0), vars.get(1));
		//contraintes.add(c);
		Csp csp = new Csp(vars, contraintes);
		
		
		
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
	}
}
