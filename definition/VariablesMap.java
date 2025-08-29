package definition;

import java.util.ArrayList;
import java.util.HashMap;

import com.sun.javafx.collections.MappingChange.Map;

import search.Anticipation;

public class VariablesMap  {
	@SuppressWarnings("hiding")
	private  HashMap<Integer, HashMap<Integer,Integer>> map = new HashMap();
	
	
	// indique que la modification courante de var au niveau de décision dl est à la position i dans la liste d'évènements
	public void set(int var, int i, int dl) {
		
		map.get(var).put(dl, i);
	}
	
	public int lastModificationOf(int var) {
		int i = Anticipation.dl;
		while (map.get(var).get(i)==-1) {
			i--;
		}
		return map.get(var).get(i);
		
		
		
	}
	
	
	
	public VariablesMap(ArrayList<evenement> events) {
		for (int i=0;i<events.size();i++) {
			HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
			for (int dl=0;dl<events.size()+1;dl++) {
				if (dl==0) {
					hm.put(dl, i);
				}
				else {
					hm.put(dl,-1);
				}
				
			}
			map.put(events.get(i).getVar().getIndex(), hm);
		}
		
	}
	
	public void reinitialize(int dl) {
		for (int var : this.map.keySet()) {
			this.set(var, -1, dl);
		}
	}
	
	public String toString() {
		String res = "Map = {";
		for (int var: map.keySet()) {
			res = res + "v" + var + " : {";
			for (int dl : map.get(var).keySet()) {
				res = res + dl +" : " + map.get(var).get(dl) + ", ";
			}
			res = res + "}, ";
		}
		res = res + "}";
		return res;
	}
	
	public static void main(String[] args) {
		Variable v1 = new Variable("v1",4,2,5);
		Variable v2 = new Variable("v2",7,3,8);
		Variable v3 = new Variable("v3",8,8,11);
		Variable[] vars = new Variable[3]; vars[0]=v1; vars[1]=v2; vars[2]=v3;
		
		evenement event1 = new evenement(v1, (Constraint) null, v1.getDomain(), "f", (ArrayList<Integer>) null, -1, 0, 0);
		evenement event2 = new evenement(v2, (Constraint) null, v2.getDomain(), "f", (ArrayList<Integer>) null, -1, 1, 0);
		evenement event3 = new evenement(v3, (Constraint) null, v3.getDomain(), "f", (ArrayList<Integer>) null, -1, 2, 0);
		ArrayList<evenement> events = new ArrayList<evenement>();
		events.add(event1); events.add(event2); events.add(event3);
		VariablesMap hm = new VariablesMap(events);
		System.out.println(hm);
		
		
	}

	
	
	
	
}
