package definition;

public class SignedLiteral implements Constraint{
	private Domain dom;
	private Variable var;
	
	// représente le signed literal v appartient à dom
	public SignedLiteral(Variable var, Domain dom) {
		this.dom = dom;
		this.var = var;
	}
	public SignedLiteral(Variable var, int i, int j) {
		this.var = var;
		this.dom = new DomainBitSet(i,j);
	}
	public void setDom(Domain dom) {
		this.dom = dom;
	}
	public void setVar(Variable var) {
		this.var = var;
	}
	
	public String toString() {
		return var.name+"e"+ dom.toString() ;
		
	}
	public Domain getDom() {
		return dom;
	}
	public Variable getVar() {
		return var;
	}
	public boolean eq(SignedLiteral lit) {
		return (this.dom.equals(lit.dom)&&this.var.equals(lit.var));
	}
	//retourne le signed literal var appartient à dom1 union dom2
	public static SignedLiteral union(Variable var, DomainBitSet dom1, DomainBitSet dom2) {
		return new SignedLiteral(var,dom1.union(dom2));
	}
	//retourne le signed literal var appartient à dom1 inter dom2
	public static SignedLiteral intersection(Variable var, DomainBitSet dom1, DomainBitSet dom2) {
		return new SignedLiteral(var,dom1.clone().intersection(dom2.clone()));
	}
	//retourne vrai ssi le domaine de v et le domaine du signed clause sont disjoints
	
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] v = new Variable[1]; v[0]=var;
		return v;
	}
	
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		if (!var.getDomain().isIncludeIn((DomainBitSet) dom)) {
			var.setDomain(((DomainBitSet) dom).intersection(var.getDomain()));
			csp.propager(var, this);
		}
	}
	
	@Override
	public boolean isConsistant() {
		// TODO Auto-generated method stub
		return var.getDomain().intersection((DomainBitSet) dom).size()!=0;
	}
	@Override
	public SignedClause explain(evenement ev) {
		// TODO Auto-generated method stub
		return null;
	}
}
