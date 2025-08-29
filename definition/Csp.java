package definition;

import java.util.ArrayList;

import search.Anticipation;

/**
 * Created by IntelliJ IDEA.
 * User: xlorca
 */
public class Csp {

    ArrayList<Variable> vars; // l'ensemble des variables du CSP. Note: les domaines sont connus au travers des variables
    ArrayList<Constraint> cons; // l'ensemble des contraintes du CSP

    public Csp() {
    	this.vars = new ArrayList<Variable>();
    	this.cons = new ArrayList<Constraint>();
    }
    public Csp(ArrayList<Variable> vars, ArrayList<Constraint> cons) {
        for (int i = 0;i<vars.size();i++){
        	for (int j=0;j<i;j++) {
        		if (vars.get(i).getIndex()==vars.get(j).getIndex()) {
        			System.out.println("2 variables différentes ont le meme index");
        			int a =1/0;
        		}
        	}
        	
        }
    	this.vars = vars;
        this.cons = cons;
    }
    public Csp(Csp csp) {
    	this.vars = csp.vars;
    	this.cons = csp.cons;
    }
    public  ArrayList<Variable> getVars() {
        return vars;
    }
    
    public ArrayList<Constraint> getConstraints() {
	return this.cons;
    }

    // retourne la premiere variable non instanciee du csp
    public Variable randomVar() {
        for (Variable v : this.vars) {
            if (!v.isInstantiated()) {
                return v;
            }
        }
        return null;
    }
    // retourne la variable ayant le plus petit domaine
    public Variable chooseVar1() {
    	int min = 100000000;
    	int imin = 0;
    	for (int i=0;i<vars.size();i++) {
    		if (vars.get(i).getDomainSize()<min && !vars.get(i).isInstantiated()) {
    			min = vars.get(i).getDomainSize();
    			imin = i;
    		}
    	}
    	return vars.get(imin);
    }
    // retourne vrai ssi toutes les variables sont instanciees
    public boolean allInstanciated() {
        for (Variable v : this.vars) {
            if (!v.isInstantiated()) {
                return false;
            }
        }
        return true;
    }

    // retourne vrai ssi l'ensemble des contraintes du CSP est verifie
    

    public String toString() {
        String s = "";
        for (Variable v : this.vars) {
        	
            s += v + "\n";
        }
        return s;
    }
    // retourne faux ssi il existe une variable avec un domaine vide ou il existe une contrainte dont toutes les
    // variables sont instanciées et qui n'est pas satisfaite.
    public boolean isConsistant() {
    	for (Variable var: this.vars) {
    		if (var.getDomainSize()==0) {
				
    			return false;
			}
    	}
    	
    	
		return true;
    	
		
    }
    public void filtrer() {
    	for (int i=0;i<this.cons.size();i++) {
    		cons.get(i).filtrer(this);
    	}
    }
    // réveille toute les contraintes dans lesquelles var est impliquée et leur
    //applique la méthode filtrer
    public void propager(Variable var, Constraint c) {
    	
    	if (this.isConsistant()) {
    		//System.out.println("b");
    		for (int i=0;i<this.cons.size();i++) {
    			
    			for (int j=0;j<cons.get(i).getVars().length;j++) {
    				if (var.equals(cons.get(i).getVars()[j])&& !cons.get(i).equals(c)) {
    					 cons.get(i).filtrer(this);
    				}
    			}
    			
    				
    		}
    	}
    	
    	
    	
    	
    }
    
    
    public void addConstraint(Constraint c) {
    	this.cons.add(c);
    	for (Variable v1: c.getVars()) {
    		boolean b = true;
    		for (Variable v2 : this.getVars()) {
    			if (v1.equals(v2)) {
    				b = false;
    			}
    		}
    		if (b) {
    			vars.add(v1);
    		}
    			
    	}
    }
    
    
    
    public Csp clone() {
    	Csp csp = new Csp(this);
    	return csp;
    }
}
