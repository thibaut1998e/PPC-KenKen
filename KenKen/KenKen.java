package KenKen;

import java.util.ArrayList;

import definition.AllDifferent;
import definition.Csp;
import definition.Division;
import definition.Ou;
import definition.Product;
import definition.Sum;
import definition.Variable;
import search.Anticipation;

public class KenKen {
	private int taille;
	private ArrayList<Zone> zones;
	private ArrayList<int[]> nbConnus; //liste des nombres dont on connait déjà la valeur, le tableau int[] a 3 valeurs, les 2 coordonnées et 
	// la valeur de la case
	public KenKen(int taille, ArrayList<Zone> zones, ArrayList<int[]> nbConnus) {
		super();
		this.taille = taille;
		this.zones = zones;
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
		
		for (Zone z:zones) {
			Variable[] vars = new Variable[z.getCases().size()];
			int i = 0;
			for (Case c:z.getCases()) {
				vars[i] = variables[c.getAbscisse()][c.getOrdonnee()];
				i++;
			}
			if (z.getOperateur().equals("*")) {
				csp.addConstraint(new Product(vars, z.getValeur()));
			}
			if (z.getOperateur().equals("+")) {
				csp.addConstraint(new Sum(vars, z.getValeur()));
			}
			if (z.getOperateur().equals("/") || z.getOperateur().equals("-")) {
				if (z.getCases().size() != 2) {
					System.out.println("une contrainte de type Division n'a que 2 variables");
					int a = 1/0;
				}
				Division d1 = new Division(vars[0],vars[1],z.getValeur(),z.getOperateur());
				Division d2 = new Division(vars[1],vars[0],z.getValeur(),z.getOperateur());
				
				csp.addConstraint(new Ou(d1,d2));
				
			}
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
