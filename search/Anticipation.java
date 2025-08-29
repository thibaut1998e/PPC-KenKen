package search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import definition.Constraint;
import definition.ConstraintElementaire;
import definition.Csp;
import definition.Domain;
import definition.DomainBitSet;
import definition.SignedClause;
import definition.SignedLiteral;
import definition.Variable;
import definition.VariablesMap;
import definition.evenement;
import sun.applet.Main;

public class Anticipation {
	public static int j=0; // compte les noeuds explorés
	public static int nbSol=0;
	public static int dl=0; // niveau de décision varie entre 0 et le nombre de variables
	public static int nbVar = 0;
	public static  ArrayList<Variable[]> solutions = new ArrayList<Variable[]>();
	public static ArrayList<evenement> evenements = new ArrayList<evenement>();
	public static int i = 0; // compte les évènements
	public static VariablesMap hm;
	public static HashMap<Integer,Integer> hmMax = new HashMap<Integer,Integer>(); //map qui stocke les maximums des variables
	public static HashMap<Integer,Integer> hmMin = new HashMap<Integer,Integer>(); //map qui stocke les minimums des variables
	
	// b = true ssi on souhaite utiliser les explications
	// b1 = true ssi on souhaite un filtrage initial
	public static void anticipation(Csp csp, boolean b, boolean b1) {
		
		if (j==0) {
			nbVar = csp.getVars().size();
			//Anticipation.stockeMinMax(csp);
			//Anticipation.initializeEvents(csp);
			//hm = new VariablesMap(evenements);
			if (b1) {
				csp.filtrer();
			}
		
		}
		j++;
		//System.out.println(j);
		if (csp.isConsistant()){
			
			if (csp.allInstanciated()) {
				ArrayList<Variable> vars = csp.getVars();
    			Variable[] vars2 = new Variable[vars.size()];
				nbSol++;
				
    			for (int i=0;i<vars.size();i++) {
    				Variable var2 = vars.get(i).clone();
    				//System.out.println(var2);
    				vars2[i] = var2;
    				
    			}
    			//System.out.println("------");
    			solutions.add(vars2);
			}
			else {
				//Variable v = csp.randomVar();
	    		Variable v = csp.chooseVar1();
				DomainBitSet dom = (DomainBitSet) v.getDomain().clone();
	    		java.util.BitSet bs = dom.getValues();
	    		
	    		for (int i = bs.nextSetBit(0); i>=0; i=bs.nextSetBit(i+1)) {
	    		     Domain[] doms = new DomainBitSet[csp.getVars().size()];
	    			 doms = stocker(csp);
	    			 v.instantiate(i);
	    			 //dl++;
	    			 //StockerEvenements(v,null,"I",new ArrayList<Variable>());
	    			 csp.propager(v, null);
	    			 anticipation(csp, b,b1);
	    			 //hm.reinitialize(dl);
	    			 //dl--;
	    			 reinitialiser(csp,doms,v); 
	    		 }
	    		 v.setDomain(dom);
			}
		}
		else {
			if (b) {
				Anticipation.analyseConflict(csp);
			}
			
		}
	}
	private static void stockeMinMax(Csp csp) {
		// TODO Auto-generated method stub
		for (Variable var:csp.getVars()) {
			
			Anticipation.hmMax.put(var.getIndex(), var.getSup());
			Anticipation.hmMin.put(var.getIndex(), var.getInf());
		}
		
	}
	// initialise la liste d'évènements avec les domaines des variables initiaux
	public static void initializeEvents(Csp csp) {
		for (Variable var:csp.getVars()) {
			evenement ev = new evenement(var, (Constraint) null, var.getDomain().clone(), 
					"EtatInit", new ArrayList<Integer>(), -1, Anticipation.i, 0);
			i++;
			evenements.add(ev);
		}
	}
	
	// fonction appelé soit lors du filtrage, soit aprrès une décision lorsqu'une variable est modifiée
	public static void StockerEvenements(Variable var, Constraint cons,  
			String nature, ArrayList<Variable> cause) {
		Domain dom = var.getDomain().clone();
		int previous;
		if (nature.equals("I")) {
			previous = -1;
		}
		else { previous = hm.lastModificationOf(var.getIndex());}
		ArrayList<Integer> causeRef = new ArrayList<Integer>();
		for (Variable v: cause) {
			int ref = hm.lastModificationOf(v.getIndex());
			causeRef.add(ref);
		}
		
		
		evenement ev = new evenement(var, (Constraint) cons, dom, nature, causeRef, previous, Anticipation.i, dl);
		
		Anticipation.evenements.add(ev);
		hm.set(var.getIndex(), i, dl);
		i++;
	}
	
	
	
	
	public static Domain[] stocker(Csp csp) {
		Domain[] doms = new DomainBitSet[csp.getVars().size()];
		for (int j=0;j<csp.getVars().size();j++) {
			 doms[j] = csp.getVars().get(j).getDomain().clone();
		 }
		 return doms;
	}
	
	public static void reinitialiser(Csp csp,Domain[] doms,Variable v) {
		for (int j=0;j<csp.getVars().size();j++) {
			if (csp.getVars().get(j)!=v) {
				csp.getVars().get(j).setDomain(doms[j]);
			}
			
		}
	}
	
	public static SignedClause explain(evenement ev) {
		return ev.getCons().explain(ev);
	}

	
	public static void analyseConflict(Csp csp) {
		
		evenement conflict_node = evenements.get(evenements.size()-1);
		SignedClause cl = explain(conflict_node);
		ArrayList<evenement> pred = predecessors(conflict_node);
		ArrayList<evenement> front = relevant(pred,cl);
		
		while (!stop_criterion2(front)) {
			evenement cur_node = last_node(front);
			front = remove(front, cur_node);
			SignedClause expl = explain(cur_node);
			cl = cl.Resolve(expl, cur_node.getVar());
			pred = predecessors(cur_node);
			pred.addAll(front);
			front = distinct(relevant(pred,cl));
			
		}
		csp.getConstraints().add(cl);
		
		
		
		
	}
	
	
	//les predecesseurs de current node sont la variable modifiée et les variables causes de cette modifiaction
	public static ArrayList<evenement> predecessors(evenement ev){
		if (ev.getCause().size()!=0) {
			ArrayList<evenement> pred = new ArrayList<evenement>();
			for (int i:ev.getCause()) {
				pred.add(evenements.get(i));
			}
			pred.add(evenements.get(ev.getPrevious()));
			return pred;
		}
		else {
			System.out.println("les predecesseurs d'une décision n'existent pas");
			int a= 1/0;
			return null;
		}
	}
	// renvoie une liste d'evenements inclue dans pred et ne contenant que des variables du clause cl
	public static ArrayList<evenement> relevant(ArrayList<evenement> pred, SignedClause cl){
		ArrayList<evenement> front = new ArrayList<evenement>();
		for (evenement ev:pred) {
			if ( cl.contains(ev.getVar())) {
				front.add(ev);
			}
		}
		return front;
	}
	//retourne la liste front à laquelle on a supprimé current node
	public static ArrayList<evenement> remove(ArrayList<evenement> front, evenement curentNode){
		ArrayList<evenement> res = new ArrayList<evenement>();
		for (evenement ev:front) {
			if (ev.getIdx()!=curentNode.getIdx()) {
				res.add(ev);
			}
		}
		if (res.size() != front.size()-1) {
			System.out.println("currentNode n'est pas dans front");
			int a = 1/0;
		}
		return res;
	}
	//recoit une liste de literals et renvoit le literal le plus proche dans l ordre de propagation
	public static evenement last_node(ArrayList<evenement> front) {
		int indexMax = 0; 
		int i=0;
		for (int j=0;j<front.size();j++) {
			if (front.get(j).getIdx()>indexMax) {
				indexMax = front.get(j).getIdx();
				i = j;
			}
		}
		return front.get(i);
		
		
		
		
	}
	
	// on cree une nouvelle liste de literals, pour chaque literal si il contient la meme variable qu'un literal déjà ajouté, 
	// on regarde lequel est le plus proche dans le graphe d'implication
	public static ArrayList<evenement> distinct(ArrayList<evenement> nodes){
		ArrayList<evenement> res = new ArrayList<evenement>();
		ArrayList<evenement> same_var = new ArrayList<evenement>(); // stocke 2 evenements ayant la meme variable
		for (evenement ev:nodes) {
			same_var = new ArrayList<evenement>();
			boolean b = true;
			for (int i=0;i<res.size();i++) {
				
				if (ev.getVar().equals(res.get(i).getVar())) {
					b = false;
					same_var.add(ev); same_var.add(res.get(i));
					res.remove(i);
				}
			}
			if (b) {
				res.add(ev);
			}
			if (!b) {
				res.add(last_node(same_var));
				
			}
		}
		return res;
	}
	
	public static boolean stop_criterion(ArrayList<evenement> front) {
		int dl = 0;
		for (evenement ev: front) {
			if (ev.getDl()>=dl) {
				dl = ev.getDl();
			}
		}
		if (dl==0) {
			return true;
		}
		int i=0; //compte le nombre d'évènements au niveau dl;
		for (evenement ev: front) {
			if (ev.getDl()==dl) {
				i++;
			}
		}
		if (i==1) {
			return true;
		 }
		return false;
		
	}
	
	public static boolean stop_criterion2(ArrayList<evenement> front) {
		return last_node(front).getNature().equals("I");
	}
	
	public static void printSolutions() {
		
		for (Variable[] sol: solutions) {
			for (Variable var:sol) {
				System.out.println(var);
			}
			System.out.println("-------------");
		}
		if (solutions.size()==0) {
			System.out.println("pas de solutions");
		}
		System.out.println("nb de noeuds" + Anticipation.j);
		System.out.println("nbSol"+Anticipation.nbSol);
		
	}
	
	
	
	
}









	
