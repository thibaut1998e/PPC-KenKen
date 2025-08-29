package definition;

public class Variable {

    public String name; // nom de la variable
    int idx; // identifiant unique
    Domain dom;// le domaine associe
   
    
    public int getIndex() {
    	return this.idx;
    }

    // construit une variable "name" definie entre les valeurs min et max (incluses)
    public Variable(String name, int idx, int min, int max) {
        this.name = name;
        this.idx = idx;
        this.dom = new DomainBitSet(min,max);
    }

    public Variable(Variable v) {
    	this.name = v.name;
    	this.idx = v.idx;
    	this.dom = v.getDomain().clone();
    }

    public DomainBitSet getDomain() {
        return (DomainBitSet) this.dom;
    }

    public void setDomain(Domain d) {
        this.dom = d;
    }
    
    // retourne vrai ssi la variable est instanciee
    public boolean isInstantiated() {
    	
        return this.dom.size() == 1;
    }

    // retourne vrai ssi le domaine de la variable contient la valeur v
    public boolean canBeInstantiatedTo(int v) {
        return this.dom.contains(v);
    }

    // retourne le nombre de valeurs dans le domaine de la variable
    public int getDomainSize() {
        return this.dom.size();
    }

    // supprime la valeur v du domaine de la variable
    public void remValue(int v) {
        this.dom.remove(v);
    }

    // instantie la variable a la valeur v
    public void instantiate(int v) {
        this.dom.fix(v);
    }

    // retourne la plus petite valeur du domaine
    public int getInf() {
        // ATTENTION A completer !!!!
        return this.dom.firstValue();
    }

    // retourne la plus grande valeur du domaine
    public int getSup() {
        // ATTENTION A completer !!!!
        return this.dom.lastValue();
    }

    // retourne la valeur affectee a la variable ssi la variable est effectivement instanciee, sinon -1
    public int getValue() {
        // ATTENTION A completer !!!!
        if (this.getDomain().size()==1) {
        	return this.dom.firstValue();
        }
    	return -1;
    }

    // teste l'égalité des identifiants
    public boolean equals(Object o) {
        // ATTENTION A completer !!!!
        Variable o1 = (Variable) o;
    	return  (this.idx==o1.idx);
    }

    public String toString() {
        return this.name + " := " + this.dom;
    }
    
    public Variable clone(){
    	Variable var = new Variable(this);
    	return var;
    }
    //retourne vrai ssi val appartient au domaine de la variable
    public boolean contains(int val) {
    	DomainBitSet dom = (DomainBitSet) this.getDomain(); 
    	java.util.BitSet bs = dom.getValues();
    	for (int i = bs.nextSetBit(0); i>=0; i=bs.nextSetBit(i+1)) {
    		if (i==val) {
    			return true;
    		}
    	}
    	return false;
    	
    }
}