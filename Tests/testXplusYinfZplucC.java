package Tests;

import java.util.ArrayList;

import definition.Constraint;
import definition.Csp;
import definition.Variable;
import definition.XplusYinfZplusC;
import search.Anticipation;
import search.SimpleRetourArriere;

public class testXplusYinfZplucC {
	
	public static void main(String[] args) {
		Variable v1 = new Variable("v1",1,2,10); Variable v2 = new Variable("v2",2,4,8); Variable v3 = new Variable("v3",3,5,8); 
		Variable v4 = new Variable("v4",4,3,6); Variable v5 = new Variable("v5",5,0,12);
		XplusYinfZplusC c1 = new XplusYinfZplusC(v1,v2,v3,2);  XplusYinfZplusC c2 = new XplusYinfZplusC(v2,v3,v5,4);
		XplusYinfZplusC c3 = new XplusYinfZplusC(v2,v4,v5,0);  
		ArrayList<Constraint> cons = new ArrayList<Constraint>(); cons.add(c1); cons.add(c2); cons.add(c3);
		ArrayList<Variable> vars = 	new ArrayList<Variable>(); vars.add(v1); vars.add(v2); vars.add(v3); vars.add(v4); vars.add(v5);
		Csp csp = new Csp(vars, cons);
		
		//SimpleRetourArriere.backTracking(csp);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
		System.out.println(Anticipation.nbSol);
		System.out.println(SimpleRetourArriere.nbSol);
		System.out.println(Anticipation.j);
		System.out.println(SimpleRetourArriere.i);
		
	
		
	}
}
