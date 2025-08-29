package definition;

import java.awt.geom.Dimension2D;
import java.util.ArrayList;
import java.util.HashMap;

import search.Anticipation;

public class Product implements Constraint  {
	private Variable[] vars;
	private int c;
	// représente la contrainte produit des variables = c (sert pour résoudre le ken ken)
	public Product(Variable[] vars, int c) {
		super();
		this.vars = vars;
		this.c = c;
	}
	
	
	public Product(Variable v1, Variable v2, int i) {
		// TODO Auto-generated constructor stub
		Variable[] v = new Variable[2]; v[0] = v1; v[1]= v2;
		vars = v;
		c = i;
	}
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		return vars;
	}

	

	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		HashMap<Integer,Integer> map = new HashMap<Integer, Integer>(); // dictionnaire dont les clés sont les index des variables
		// et les valeurs 0 ou 1 pour indiquer si les variables ont été modifiées
		for (Variable var:this.getVars()) {
			map.put(var.getIndex(), 0);
		}
		filtrer(csp, map);
		
		
		
		
	}
	
	public void filtrer(Csp csp, HashMap<Integer, Integer> bools) {
		ArrayList<Variable> uninstanciedVars = new ArrayList<Variable>();
		int res = 1; // le produit des variables instanciés
		for (Variable v: vars) {
			if (!v.isInstantiated()) {
				uninstanciedVars.add(v);
			}
			else {
				res = res * v.getValue();
				//System.out.println(v);
			}
		}
		
		if (uninstanciedVars.size()==0) {
			uninstanciedVars.add(vars[0]);
			res = res / vars[0].getValue();
			
			
		}
		
		//System.out.println(uninstanciedVars.size());
		int a = c/res;
		//System.out.println("c=" + c);System.out.println("res=" +res); System.out.println("a="+a);
		
		ArrayList<Integer> diviseurs = diviseurs(a);
		if (uninstanciedVars.size() == 1) {
			// si il ne reste plus qu'une seule variable non instanciée dans la contrainte, elle vaut nécessairement c/res si cette valeur 
			// est contenue dans son domaine sinon il y a un conflit
			boolean b = false;
			Variable var = uninstanciedVars.get(0);
			DomainBitSet dom = (DomainBitSet) var.getDomain().clone();
			java.util.BitSet bs = dom.getValues();
			for (int i = bs.nextSetBit(0); i >=0; i = bs.nextSetBit(i+1)) {
				if (i!=a) {
					var.remValue(i);
					b = true;
				}
			}
			
			if (b) {
				csp.propager(var, this);
			}
			
		}
		
		else {
			
			
			
			for (int j=0; j<uninstanciedVars.size();j++) {
				Variable v = uninstanciedVars.get(j);
				DomainBitSet dom = (DomainBitSet) v.getDomain().clone();
				java.util.BitSet bs = dom.getValues();
				for (int i = bs.nextSetBit(0); i >=0; i = bs.nextSetBit(i+1)) {
					if (!diviseurs.contains(i)) {
						v.remValue(i);
						bools.put(v.getIndex(), 1);
					}
				}
				if (v.isInstantiated()) {
					this.filtrer(csp, bools);
				}
				
			}
			
			
			for (Variable v: this.getVars()) {
				if (bools.get(v.getIndex()) == 1) {
					csp.propager(v, this);
				}
			}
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
	
	public static ArrayList<Integer> diviseurs(int a){
		ArrayList<Integer> L = new ArrayList<Integer>();
		for (int i=1;i<=a;i++) {
			float a0 = (float) a;
			float i0 = (float) i;
			if ( a0/i0 == (int) (a0/i0)) {
				L.add(i);
				
			}
		}
		return L;
	}
	
	
	
	public static void main(String[] args) {
		
		
	}



	

}
