package definition;

import java.util.ArrayList;

public class evenement {
	private Variable var;
	private Constraint cons;
	
	private Domain domAp;
	private String nature;
	private ArrayList<Integer> cause;
	private int previous;
	private int idx;
	private int dl; //decision level
	
	
	
	public evenement(Variable var, Constraint cons, Domain domAp, String nature,
			ArrayList<Integer> cause, int previous, int idx, int dl) {
		super();
		this.var = var;
		this.cons = cons;
		
		this.domAp = domAp;
		this.nature = nature;
		this.cause = cause;
		this.previous = previous;
		this.idx = idx;
		this.dl = dl;
	}
	
	@Override
	public String toString() {
		if (cons!=null){
			return "evenement [var=" + var + ", cons=" + cons + ",  domAp=" + domAp + ", nature="
					+ nature + ", cause=" + cause + ", previous=" + previous + ", idx=" + idx + ", dl=" + dl + "]";
		}
		return "evenement [var=" + var + ", cons=" + "null" + ",  domAp=" + domAp + ", nature="
		+ nature + ", cause=" + cause + ", previous=" + previous + ", idx=" + idx + ", dl=" + dl + "]";
		
	}

	public int getIdx() {
		return idx;
	}

	public void setIdx(int idx) {
		this.idx = idx;
	}

	public int getDl() {
		return dl;
	}

	public void setDl(int dl) {
		this.dl = dl;
	}

	public Variable getVar() {
		return var;
	}
	public void setVar(Variable var) {
		this.var = var;
	}
	public Constraint getCons() {
		return cons;
	}
	public void setCons(Constraint cons) {
		this.cons = cons;
	}
	
	
	public Domain getDomAp() {
		return domAp;
	}
	public void setDomAp(Domain domAp) {
		this.domAp = domAp;
	}
	public String getNature() {
		return nature;
	}
	public void setNature(String nature) {
		this.nature = nature;
	}
	public ArrayList<Integer> getCause() {
		return cause;
	}
	public void setCause(ArrayList<Integer> cause) {
		this.cause = cause;
	}
	public int getPrevious() {
		return previous;
	}
	public void setPrevious(int previous) {
		this.previous = previous;
	}
	//renvoie la variable cause si elle est unique
	
	
	public SignedLiteral transformIntoLiteral() {
		return new SignedLiteral(this.getVar(),this.getDomAp());
	}
}
