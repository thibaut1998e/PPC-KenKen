package Tests;

import java.util.ArrayList;

import definition.AllDifferent;
import definition.Constraint;
import definition.Csp;
import definition.Variable;
import search.Anticipation;
import search.SimpleRetourArriere;

public class PetitCarreMagique {
	public static void main(String[] args) {
		
		int n = 4;
		Variable[][] vars = new Variable[n][n];
		
		ArrayList<Variable> vars2 = new ArrayList<Variable>();
		for (int i=0;i<n;i++) {
			for (int j=0;j<n;j++) {
				Variable var = new Variable("v"+i+j,n*i+j,0,n-1);
				vars[i][j] = var;
				System.out.println(n*i+j);
				vars2.add(var);
			}
		
		}
		ArrayList<Constraint> constraints = new ArrayList<Constraint>();
		for (int i=0;i<n;i++) {
			Constraint cons = new AllDifferent(vars[i]);
			constraints.add(cons);
		}
		for (int j=0;j<n;j++) {
			
			Variable[] V = new Variable[n];
			for (int i=0;i<n;i++) {
				V[i] = vars[i][j];
			}
			Constraint cons = new AllDifferent(V);
			constraints.add(cons);
		}
		
		Csp csp = new Csp(vars2,constraints);
		
		Anticipation.anticipation(csp, false, true);
		int j = Anticipation.j;
		Anticipation.printSolutions();
		System.out.println(j);
		
		
		
		

	
	}
}
