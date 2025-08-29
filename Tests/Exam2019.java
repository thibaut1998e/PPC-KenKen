package Tests;

import java.util.ArrayList;

import definition.AllDifferent;
import definition.Constraint;
import definition.ConstraintElementaire;
import definition.ContrainteExam2019;
import definition.Csp;
import definition.Variable;
import search.Anticipation;

public class Exam2019 {
	public static void resolutionPb(int valMax) {
		ArrayList<Variable> vars = new ArrayList<Variable>();
		for (int i=0; i<10;i++) {
			Variable var = new Variable("v"+i, i, 1, valMax);
			vars.add(var);
		}
		ConstraintElementaire c1 = new ConstraintElementaire(vars.get(0), "<", vars.get(9));
		ConstraintElementaire c2 = new ConstraintElementaire(vars.get(0), "<=", vars.get(3));
		AllDifferent c3 = new AllDifferent(vars.get(0), vars.get(7));
		ConstraintElementaire c4 = new ConstraintElementaire(vars.get(1), "<", vars.get(4));
		ConstraintElementaire c5 = new ConstraintElementaire(vars.get(2), "<", vars.get(3));
		AllDifferent c6 = new AllDifferent(vars.get(2), vars.get(4));
		ConstraintElementaire c7 = new ConstraintElementaire(vars.get(8), "<=", vars.get(3));
		ConstraintElementaire c8 = new ConstraintElementaire(vars.get(6), "<", vars.get(4));
		AllDifferent c9 = new AllDifferent(vars.get(4), vars.get(7));
		ConstraintElementaire c10 = new ConstraintElementaire(vars.get(4), "<", vars.get(9));
		ConstraintElementaire c11 = new ConstraintElementaire(vars.get(5), "<", vars.get(9));
		ConstraintElementaire c12 = new ConstraintElementaire(vars.get(6), "<=", vars.get(8));
		ConstraintElementaire c13 = new ConstraintElementaire(vars.get(6), "<", vars.get(9));
		ConstraintElementaire c14 = new ConstraintElementaire(vars.get(9), "<", vars.get(7));
		ConstraintElementaire c15 = new ConstraintElementaire(vars.get(9), "<", vars.get(8));
		
		
		ArrayList<Constraint> contraintes = new ArrayList<Constraint>();
		contraintes.add(c1); contraintes.add(c2); contraintes.add(c3); contraintes.add(c4); contraintes.add(c5); contraintes.add(c6);
		 contraintes.add(c7); contraintes.add(c8); contraintes.add(c9); contraintes.add(c10); contraintes.add(c11); contraintes.add(c12);
		 contraintes.add(c13); contraintes.add(c14); contraintes.add(c15); 
		 
		Csp csp = new Csp(vars, contraintes);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
}
	
	public static void circuitsInterieursEtDifferents(int n) {
		ArrayList<Variable>  vars = new ArrayList<Variable>();
		ArrayList<Constraint> contraintes = new ArrayList<Constraint>();
		for (int i=0; i<n; i++) {
			Variable v = new Variable("v"+i, i, 1, 10);
			vars.add(v);
		}
		for (int i=1; i<n; i++) {
			ConstraintElementaire cons = new ConstraintElementaire(vars.get(i-1),"<=" ,vars.get(i)); 
			ConstraintElementaire cons2 = new ConstraintElementaire(vars.get(i-1),"!=" ,vars.get(i)); 
			contraintes.add(cons);contraintes.add(cons2);
		}
		contraintes.add(new ConstraintElementaire(vars.get(n-1),"<=" ,vars.get(0)));
		contraintes.add(new ConstraintElementaire(vars.get(n-1),"!=" ,vars.get(0)));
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
			ConstraintElementaire cons = new ConstraintElementaire(vars.get(i-1),"<=" ,vars.get(i)); 
			
			contraintes.add(cons);
		}
		contraintes.add(new ConstraintElementaire(vars.get(n-1),"<=" ,vars.get(0)));
		
		Csp csp = new Csp(vars, contraintes);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
	}
	
	public static void circuitsInterieursStrict(int n) {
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
		//resolutionPb(3);
		//resolutionPb(5); // 199 solutions
		//resolutionPb(6); //2126 solutions
		//resolutionPb(7); //14172
		//resolutionPb(8); //69284
		//circuitsInterieurs(940);
		//circuitsInterieursEtDifferents(2000);
		//circuitsInterieursStrict(100000);
		Variable x = new Variable("x", 1, 6, 10);
		Variable y = new Variable("y", 2, 1, 5);
		Variable m = new Variable("m", 3, 4, 7);
		ContrainteExam2019 c = new ContrainteExam2019(x,y,m);
		Csp csp = new Csp();
		csp.addConstraint(c);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
		
		
		
		
		
		
		
		
	}
}
