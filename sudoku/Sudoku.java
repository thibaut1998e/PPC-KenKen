package sudoku;

import java.util.ArrayList;
import java.util.List;

import definition.AllDifferent;
import definition.Constraint;
import definition.Csp;
import definition.Variable;
import search.Anticipation;


public class Sudoku {
	public Variable[][] variables;
	public ArrayList<Constraint> constraints;
	public Sudoku(List<int[]> valeurs){
		//valeurs est une liste de triplets les 2 premiers sont les coordonnées d'une case
		//le 3eme est sa valeur. 
		variables = new Variable[9][9];
		for (int i=0;i<9;i++) {
			for (int j=0;j<9;j++) {
				
				boolean b = false;
				for (int[] elt:valeurs) {
					if (i==elt[0] && j==elt[1]) {
						b = true;
						Variable v = new Variable("v"+i+j,9*i+j,elt[2],elt[2]);
						variables[i][j]=v;
					}
				}
				if (!b){
					Variable v = new Variable("v"+i+j,9*i+j,1,9);
					variables[i][j] = v;
				}
				
			}
		}
		constraints =  new ArrayList<Constraint>();
		for (int i=0;i<9;i++) {
			Constraint cons = new AllDifferent(variables[i]);
			constraints.add(cons);
		}
		for (int j=0;j<9;j++) {
			
			Variable[] V = new Variable[9];
			for (int i=0;i<9;i++) {
				V[i] = variables[i][j];
			}
			Constraint cons = new AllDifferent(V);
			constraints.add(cons);
		}
		
		for (int k=0;k<9;k++) {
			Variable[] vars = new Variable[9];
			int i = 3*(k/3);
			int j = 3*(k%3);
			for (int l=i;l<i+3;l++) {
				for (int m=j;m<j+3;m++) {
					vars[3*(l-i)+m-j] = variables[l][m];
				}
				
			}
			Constraint cons = new AllDifferent(vars);
			constraints.add(cons);
		}
		
	}
	public Sudoku(Variable[] vars) {
		variables = new Variable[9][9];
		for (int i=0;i<81;i++) {
			variables[i/9][i%9] = vars[i];
		}
	}
	
	
	
	public ArrayList<Variable> transform() {
		 ArrayList<Variable> vars = new  ArrayList<Variable>();
		for (int i=0;i<9;i++) {
			for (int j=0;j<9;j++) {
				vars.add(variables[i][j]);
			}
		}
		return vars;
		
	}
	
	public String toString() {
		String res = "";
		for (int i=0;i<9;i++) {
			for (int j=0;j<9;j++) {
				if (variables[i][j].getDomainSize()==1) {
					res = res + variables[i][j].getValue() +" ";
				}
				else{
					res = res + "* ";
				}
			}
			res = res + "\n";	
		}
		
		return res;
		
	}
	
	public String resolve() {
		Csp csp = new Csp(this.transform(),this.constraints);
		Anticipation.anticipation(csp, false, true);
		Variable[] vars = Anticipation.solutions.get(0);
		Sudoku solution = new Sudoku(vars);
		System.out.println(Anticipation.j);
		return solution.toString();
	}
	
	
	public static void main(String[] args) {
		List<int[]> valeurs = new ArrayList<int[]>();
		int[] elt1 = new int[3]; elt1[0]=0;elt1[1]=2;elt1[2]=7;valeurs.add(elt1);
		int[] elt2= new int[3];elt2[0]=0;elt2[1]=3;elt2[2]=5;valeurs.add(elt2);
		int[] elt3 = new int[3];elt3[0]=0;elt3[1]=6;elt3[2]=3;valeurs.add(elt3);
		int[] elt4 = new int[3];elt4[0]=1;elt4[1]=1;elt4[2]=4;valeurs.add(elt4);
		int[] elt5 = new int[3];elt5[0]=1;elt5[1]=4;elt5[2]=2;valeurs.add(elt5);
		int[] elt6 = new int[3];elt6[0]=1;elt6[1]=6;elt6[2]=1;valeurs.add(elt6);
		int[] elt7 = new int[3];elt7[0]=2;elt7[1]=0;elt7[2]=1;valeurs.add(elt7);
		int[] elt8 = new int[3];elt8[0]=2;elt8[1]=4;elt8[2]=7;valeurs.add(elt8);
		int[] elt9 = new int[3];elt9[0]=2;elt9[1]=7;elt9[2]=5;valeurs.add(elt9);
		int[] elt10 = new int[3];elt10[0]=3;elt10[1]=2;elt10[2]=3;valeurs.add(elt10);
		int[] elt11 = new int[3];elt11[0]=3;elt11[1]=3;elt11[2]=1;valeurs.add(elt11);
		int[] elt12 = new int[3];elt12[0]=3;elt12[1]=4;elt12[2]=4;valeurs.add(elt12);
		int[] elt13 = new int[3];elt13[0]=3;elt13[1]=6;elt13[2]=2;valeurs.add(elt13);
		int[] elt14 = new int[3];elt14[0]=3;elt14[1]=8;elt14[2]=6;valeurs.add(elt14);
		int[] elt15 = new int[3];elt15[0]=4;elt15[1]=0;elt15[2]=4;valeurs.add(elt15);
		int[] elt16 = new int[3];elt16[0]=4;elt16[1]=5;elt16[2]=2;valeurs.add(elt16);
		int[] elt17 = new int[3];elt17[0]=4;elt17[1]=6;elt17[2]=7;valeurs.add(elt17);
		int[] elt18 = new int[3];elt18[0]=5;elt18[1]=1;elt18[2]=6;valeurs.add(elt18);
		int[] elt19 = new int[3];elt19[0]=5;elt19[1]=2;elt19[2]=5;valeurs.add(elt19);
		int[] elt20 = new int[3];elt20[0]=5;elt20[1]=4;elt20[2]=3;valeurs.add(elt20);
		int[] elt21 = new int[3];elt21[0]=5;elt21[1]=8;elt21[2]=8;valeurs.add(elt21);
		int[] elt22 = new int[3];elt22[0]=6;elt22[1]=1;elt22[2]=7;valeurs.add(elt22);
		int[] elt23 = new int[3];elt23[0]=6;elt23[1]=2;elt23[2]=1;valeurs.add(elt23);
		int[] elt24 = new int[3];elt24[0]=6;elt24[1]=6;elt24[2]=6;valeurs.add(elt24);
		int[] elt25 = new int[3];elt25[0]=7;elt25[1]=0;elt25[2]=8;valeurs.add(elt25);
		int[] elt26 = new int[3];elt26[0]=8;elt26[1]=1;elt26[2]=5;valeurs.add(elt26);
		int[] elt27 = new int[3];elt27[0]=8;elt27[1]=3;elt27[2]=7;valeurs.add(elt27);
		int[] elt28 = new int[3];elt28[0]=8;elt28[1]=7;elt28[2]=4;valeurs.add(elt28);
		int[] elt29 = new int[3];elt29[0]=8;elt29[1]=8;elt29[2]=1;valeurs.add(elt29);
		int[] elt30 = new int[3];elt30[0]=4;elt30[1]=4;elt30[2]=6;valeurs.add(elt30);
		Sudoku sudok = new Sudoku(valeurs);
		System.out.println(sudok.toString());
	
		System.out.println(sudok.resolve());
		
	}
}
