package definition;
import java.util.BitSet;
import java.util.Iterator;

public class DomainBitSet implements Domain {

    BitSet values; // un bitset represente le domaine (voir api java pour plus d'infos)

    // Construit un domaine dont les valeurs sont comprises entre min et max (inclus)
    public DomainBitSet(BitSet val) {
    	this.values = val;
    }
    
    public DomainBitSet(int min, int max) {
    	this.values = new BitSet();
    	if (min<=max+1) {
    		this.values.set(min,max+1);
    	}
    	else {
    		this.values.clear();
    	}
    }

    public DomainBitSet(DomainBitSet dom) {
	this.values = (BitSet) dom.values.clone();
    }
    
    public DomainBitSet clone() {
	// ATTENTION A completer !!!!
    	
    	DomainBitSet dom = new DomainBitSet(this);
    	return  dom;
    }

    public BitSet getValues() {
		return values;
	}

	// retourne la taille du domaine, ie le nombre de valeurs dans le domaine
    public int size() {
	return this.values.cardinality();
    }

    // retourne la premiere valeur du domaine
    public int firstValue() {
	// ATTENTION A completer !!!!
	return this.values.nextSetBit(0);
    }

    // retourne la derniere valeur du domaine
    public int lastValue() {
	// ATTENTION A completer !!!!
	return this.values.previousSetBit(100000);
    }

    public String toString() {
	return this.values.toString();
    }

    public Iterator<Integer> iterator() {
	// ATTENTION a completer
	return null;
    }

    public boolean contains(int v) {
    	BitSet set = new BitSet();
    	set.set(v);
    	return this.values.intersects(set);
    }

    public void remove(int v) {
	// TODO Auto-generated method stub
	this.values.clear(v);
    }

    public void fix(int v) {
    	this.values.clear();
    	this.values.set(v,v+1);
	
    }
    
    public boolean eq(DomainBitSet dom) {
    	return this.getValues().equals(dom.getValues());
    }
    //retourne l'intersection de this et dom
    public DomainBitSet intersection(DomainBitSet dom) {
    	BitSet res = new BitSet();
    	res = (BitSet) this.getValues().clone();
    	res.and(dom.getValues());
    	return new DomainBitSet(res);
    }
  //retourne l'union de this et dom
    public DomainBitSet union(DomainBitSet dom) {
    	BitSet res = new BitSet();
    	res = (BitSet) this.getValues().clone();
    	res.or(dom.getValues());
    	return new DomainBitSet(res);
    }
    public boolean isIncludeIn(DomainBitSet dom) {
    	for (int i=values.nextSetBit(0);i>=0;i=values.nextSetBit(i+1)) {
    		if (!dom.contains(i)) {
    			return false;
    		}
    	}
    	return true;
    }
    
    public static void main(String[] args) {
		/*DomainBitSet d1 = new DomainBitSet(4,8);
		DomainBitSet d2 = new DomainBitSet(10,15);
		DomainBitSet d3 = d1.union(d2);
		System.out.println(d1);
		System.out.println(d2);
		System.out.println(d3);
		*/
    	DomainBitSet d1 = new DomainBitSet(10,16);
    	DomainBitSet d2 = new DomainBitSet(12,15);
    	System.out.println(d1.isIncludeIn(d2));
    }
}
