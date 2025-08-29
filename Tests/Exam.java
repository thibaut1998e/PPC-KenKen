package Tests;
import java.util.ArrayList;

import definition.*;
import search.*;
public class Exam {
	public static void resolutionPb(int valMax) {
		ArrayList<Variable> vars = new ArrayList<Variable>();
		for (int i=0; i<10;i++) {
			Variable var = new Variable("v"+i, i, 1, valMax);
			vars.add(var);
		}
		ConstraintElementaire c1 = new ConstraintElementaire(vars.get(9), "<=", vars.get(0));
		ConstraintElementaire c2 = new ConstraintElementaire(vars.get(9), "<=", vars.get(2));
		ConstraintElementaire c3 = new ConstraintElementaire(vars.get(9), "<", vars.get(4));
		ConstraintElementaire c4 = new ConstraintElementaire(vars.get(0), "<", vars.get(1));
		ConstraintElementaire c5 = new ConstraintElementaire(vars.get(0), "<", vars.get(4));
		ConstraintElementaire c6 = new ConstraintElementaire(vars.get(0), "<=", vars.get(7));
		ConstraintElementaire c7 = new ConstraintElementaire(vars.get(1), "<=", vars.get(6));
		AllDifferent c8 = new AllDifferent(vars.get(2), vars.get(4));
		AllDifferent c9 = new AllDifferent(vars.get(2), vars.get(5));
		AllDifferent c10 = new AllDifferent(vars.get(4), vars.get(5));
		ConstraintElementaire c11 = new ConstraintElementaire(vars.get(4), "<", vars.get(6));
		ConstraintElementaire c12 = new ConstraintElementaire(vars.get(4), "<", vars.get(3));
		AllDifferent c13 = new AllDifferent(vars.get(7), vars.get(8));
		ConstraintElementaire c14 = new ConstraintElementaire(vars.get(5), "<=", vars.get(8));
		AllDifferent c15 = new AllDifferent(vars.get(6), vars.get(3));
		ConstraintElementaire c16 = new ConstraintElementaire(vars.get(8), "<", vars.get(6));
		ConstraintElementaire c17 = new ConstraintElementaire(vars.get(3), "<=", vars.get(8));
		
		ArrayList<Constraint> contraintes = new ArrayList<Constraint>();
		contraintes.add(c1); contraintes.add(c2); contraintes.add(c3); contraintes.add(c4); contraintes.add(c5); contraintes.add(c6);
		 contraintes.add(c7); contraintes.add(c8); contraintes.add(c9); contraintes.add(c10); contraintes.add(c11); contraintes.add(c12);
		 contraintes.add(c13); contraintes.add(c14); contraintes.add(c15); contraintes.add(c16); contraintes.add(c17);
		 
		Csp csp = new Csp(vars, contraintes);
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
			ConstraintElementaire cons = new ConstraintElementaire(vars.get(i-1),"<" ,vars.get(i)); 
			contraintes.add(cons);
		}
		contraintes.add(new ConstraintElementaire(vars.get(n-1),"<" ,vars.get(0)));
		Csp csp = new Csp(vars, contraintes);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
	}
	
	public static void main(String[] args) {
		circuitsInterieurs(10000);
	}
	
	public static void question3() {
		Variable s = new Variable("s", 1, 0, 12);
		Variable x = new Variable("x", 2, 3, 5);
		Variable y = new Variable("y", 3, 2, 10); 
		Csp csp = new Csp();
		SegalXplusY c = new SegalXplusY(x, y, s);
		csp.addConstraint(c);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
		
	}
	
	
}
