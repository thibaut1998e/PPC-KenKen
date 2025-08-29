package Kako;

import java.util.ArrayList;

import KenKen.Case;
import KenKen.Zone;
import definition.AllDifferent;
import definition.ConstraintElementaire;
import definition.Csp;
import definition.Variable;
import search.Anticipation;

public class Futoshoki {
	private int taille;
	private ArrayList<Case[]> cases;
	private ArrayList<int[]> nbConnus; //liste des nombres dont on connait déjà la valeur, le tableau int[] a 3 valeurs, les 2 coordonnées et 
	// la valeur de la case
	public Futoshoki(int taille, ArrayList<Case[]> cases, ArrayList<int[]> nbConnus) {
		super();
		this.taille = taille;
		this.cases = cases;
		this.nbConnus = nbConnus;
	}
	
	public void resolve() {
		Variable[][] variables = new Variable[taille][taille];
		
		// initialise le tableau des variables et ajoute les contraintes Alldiffeent sur lees lignes
		Csp csp = new Csp();
		for (int i=0;i<taille;i++) {
			Variable[] vars = new Variable[taille];
			for (int j=0;j<taille;j++) {
				variables[i][j] = new Variable("v"+i+j, taille*i+j, 1, taille);
				vars[j] = variables[i][j];
			}	
			csp.addConstraint(new AllDifferent(vars));
		}
		
		for (int j=0;j<taille;j++) {
			Variable[] vars = new Variable[taille];
			for (int i=0;i<taille;i++) {
				
				vars[i] = variables[i][j];
			}	
			csp.addConstraint(new AllDifferent(vars));
		}
		
		for (int[] nbConnu: nbConnus) {
			variables[nbConnu[0]][nbConnu[1]].instantiate(nbConnu[2]);
		}
		for (Case[] c : cases) {
			ConstraintElementaire cons = new ConstraintElementaire(variables[c[0].getAbscisse()][c[0].getOrdonnee()], "<=", 
					variables[c[1].getAbscisse()][c[1].getOrdonnee()]);
			csp.addConstraint(cons);
		}
		Anticipation.anticipation(csp, false, true);
		
		Variable[] solution = Anticipation.solutions.get(0);
		String res = "";
		for (int i=0; i<taille; i++) {
			for (int j=0; j<taille; j++) {
				res = res + solution[taille*i+j].getValue() + " ";
			}
			res = res + "\n";
		}
		System.out.println(res);
		System.out.println(Anticipation.j);
		
		
	}
}
