package search;
import java.lang.System;
import java.util.ArrayList;

import definition.*;
public class SimpleRetourArriere {
	public static int i=0;
	public static int nbSol=0;
	public static void backTracking(Csp csp) {
		i++;
		
		if (csp.isConsistant()){
			if (csp.allInstanciated()) {
				 ArrayList<Variable> vars = csp.getVars();
    			System.out.println("solution");
    			nbSol++;
    			for (int i=0;i<vars.size();i++) {
    				
    				System.out.println(vars.get(i));
    			}
			}
			else {
				Variable v = csp.randomVar();
	    		DomainBitSet dom = (DomainBitSet) v.getDomain().clone();
	    		java.util.BitSet bs = dom.getValues();
	    		
	    		for (int i = bs.nextSetBit(0); i>=0; i=bs.nextSetBit(i+1)) {
	    		     
	    			 v.instantiate(i);
	    			 backTracking(csp);
	    			 
	    		 }
	    		 v.setDomain(dom);
			}
		}
	}



}
