package definition;

import java.util.ArrayList;
import java.util.HashMap;


import search.Anticipation;

public class Sum extends LinearRelation {

	public Sum(Variable[] vars, int c) {
		super(vars, listDe1(vars), c);
		
	}
	
	public static Variable[] f(Variable v1,Variable v2) {
		Variable[] vars = new Variable[2]; vars[0]=v1; vars[1]=v2;
		return vars;
	}
	
	public Sum(Variable v1, Variable v2, int c) {
		this(f(v1,v2),c);
	}


	public static int[] listDe1(Variable[] vars) {
		int[] coeffs = new int[vars.length];
		for (int i=0;i<vars.length;i++) {
			coeffs[i] = 1;
		}
		return coeffs;
	}
	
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
		int res = 0; // la somme des variables instanciées
		for (Variable v: getVars()) {
			if (!v.isInstantiated()) {
				uninstanciedVars.add(v);
			}
			else {
				res = res + v.getValue();
				//System.out.println(v);
			}
		}
		
		if (uninstanciedVars.size()==0) {
			uninstanciedVars.add(getVars()[0]);
			res = res - getVars()[0].getValue();
			
			
		}
		
		//System.out.println(uninstanciedVars.size());
		int a = c - res; // la somme des variables non instanciées doit valoir a
		//System.out.println("c=" + c);System.out.println("res=" +res); System.out.println("a="+a);
		
		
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
			
			
			
			for (Variable v:uninstanciedVars) {
				int sommMin = 0; // la somme des minimums des variables non instanciées exeptée v
				for (Variable v1:uninstanciedVars) {
					if (!v1.equals(v)) {
						sommMin = sommMin + v1.getInf();
					}
				}
				DomainBitSet dom = (DomainBitSet) v.getDomain().clone();
				java.util.BitSet bs = dom.getValues();
				for (int i = bs.nextSetBit(0); i >=0; i = bs.nextSetBit(i+1)) {
					if (i > a - sommMin) {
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
	public static void main(String[] args) {
		Variable v1 = new Variable("v1", 1, 2,8); Variable v2 = new Variable("v2", 2, 3,7);Variable v3 = new Variable("v3", 3, 4,10);
		Variable v4 = new Variable("v4", 4, 2,8);
		Variable[] vars = new Variable[3]; vars[0]=v1;vars[1]=v2;vars[2]=v3;
		Variable[] vars2 = new Variable[3]; vars2[0] = v1;vars2[1] = v2;vars2[2] = v4;
		Sum somme = new Sum(vars, 21);
		Sum somme2 = new Sum(vars2, 18);
		
		Csp csp = new Csp(); csp.addConstraint(somme); csp.addConstraint(somme2);
		Product p = new Product(v1,v2,49); csp.addConstraint(p);
		Anticipation.anticipation(csp, false, true);
		Anticipation.printSolutions();
	}
}

	


