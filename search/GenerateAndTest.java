package search;



import java.util.ArrayList;

import definition.*;


/**
 * Created by IntelliJ IDEA.
 * User: xlorca
 */
public class GenerateAndTest {
	public static int i =0;
	
    public static void bruteForceSearch(Csp csp) {
        // ATTENTION A completer !!!!
    	i++;
    	if (csp.allInstanciated()) {
    		
    		if (csp.isConsistant()) {
    			 ArrayList<Variable> vars = csp.getVars();
    			System.out.println("solution");
    			for (int i=0;i<vars.size();i++) {
    				
    				System.out.println(vars.get(i));
    			}
    		}
    	}
    	else {
    		Variable v = csp.randomVar();
    		DomainBitSet dom = (DomainBitSet) v.getDomain().clone();
    		java.util.BitSet bs = dom.getValues();
    		
    		for (int i = 0; i>=0; i=bs.nextSetBit(i+1)) {
    		     
    			 v.instantiate(i);
    			 bruteForceSearch(csp);
    			 
    		 }
    		 v.setDomain(dom);
    	  }
    	 
    }
    





}
