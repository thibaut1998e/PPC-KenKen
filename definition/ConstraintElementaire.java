package definition;

import java.util.ArrayList;

import search.Anticipation;

public class ConstraintElementaire implements Constraint{
	private Variable var1;
	private Variable var2;
	private String relation;
	public ConstraintElementaire(Variable var1, String relation, Variable var2) {
		this.var1 = var1;
		this.var2 = var2;
		this.relation = relation;
	}
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[2];
		vars[0] = this.var1;
		vars[1] = this.var2;
		return vars;
	}
	public boolean allInstancied() {
		
		return (var1.getDomain().size()==1 && var2.getDomain().size()==1);
	}
	
	
	
	
	
	
	
	public static int max(int a, int b) {
		if (a>=b) {
			return a;
		}
		return b;
		
	}
	
	
	public static int min(int a, int b) {
		if (a<=b) {
			return a;
		}
		return b;
		
	}
	
	public boolean isNecessary() {
		// TODO Auto-generated method stub
		return false;
	}
	
	@Override
	public void filtrer(Csp csp) {
		
		boolean b1 = false;
		boolean b2 = false;
		if (this.relation.equals("<=")) {
			
				if (var2.getInf() < var1.getInf()) {
					var2.setDomain(new DomainBitSet(var1.getInf(), var2.getSup()));
					b2 = true;
				}
				
				
				if (b2) {
					ArrayList<Variable> list = new ArrayList<Variable>(); list.add(var1);
					//Anticipation.StockerEvenements(var2,this,"BI",list);
				}
				
				if (var2.getDomain().size()!=0) {
					
					if (var1.getSup()>var2.getSup()) {
						var1.setDomain(new DomainBitSet(var1.getInf(), var2.getSup()));
						b1 = true;
					}
					
					
					if (b1) {
						ArrayList<Variable> list1 = new ArrayList<Variable>(); list1.add(var2);
						//Anticipation.StockerEvenements(var1,this,"BS",list1);
					}
				}
				
				
		}
		if (this.relation.equals("<")) {
			DomainBitSet dom1 = (DomainBitSet) var1.getDomain().clone();
			DomainBitSet dom2 = (DomainBitSet) var2.getDomain().clone();
			java.util.BitSet bs1 = dom1.getValues();
			java.util.BitSet bs2 = dom2.getValues();
			
			for (int i = bs2.nextSetBit(0); i>=0; i=bs2.nextSetBit(i+1)) {
				
				if (i<=this.var1.getInf()) {
					var2.remValue(i);
					b2 = true;
				}
			
			}
			for (int i = bs1.nextSetBit(0); i>=0; i=bs1.nextSetBit(i+1)) {
				if (i>=this.var2.getSup()) {
					var1.remValue(i);
				
					b1 = true;
				}
			}
		}
		if (this.relation.equals("!=")) {
			if (var1.isInstantiated()) {
				var2.remValue(var1.getValue());
				b2 = true;
			}
			if (var2.isInstantiated()) {
				var1.remValue(var2.getValue());
				b1 = true;
			}
			
		}
		
		if (b1) {
			csp.propager(var1, this);
		}
		if (b2) {
			csp.propager(var2, this);
		}
		
		
	}
	public SignedClause explain(evenement ev) {
		ConstraintElementaire cons = (ConstraintElementaire) ev.getCons();
		int m = 0;
		if (ev.getNature().equals("BI")){
			// contraint a<=b
			Variable a = Anticipation.evenements.get(ev.getCause().get(0)).getVar(); // la variable cause
			Variable b = ev.getVar();
			m = Anticipation.evenements.get(ev.getCause().get(0)).getDomAp().firstValue(); // m = min(D(a))
			SignedLiteral sl1 = new SignedLiteral(a,new DomainBitSet(Anticipation.hmMin.get(a.getIndex()),m-1));
			SignedLiteral sl2 = new SignedLiteral(b, new DomainBitSet(m,Anticipation.hmMax.get(b.getIndex())));
			SignedClause sc = new SignedClause(); sc.addLiteral(sl1);sc.addLiteral(sl2);
			return sc;
		}
		if (ev.getNature().equals("BS")) {
			Variable b = Anticipation.evenements.get(ev.getCause().get(0)).getVar();
			Variable a = ev.getVar();
			m = Anticipation.evenements.get(ev.getCause().get(0)).getDomAp().lastValue();    //le max de b avant l'evenement
			SignedLiteral sl1 = new SignedLiteral(a,new DomainBitSet(Anticipation.hmMin.get(a.getIndex()),m));
			SignedLiteral sl2 = new SignedLiteral(b, new DomainBitSet(m+1,Anticipation.hmMax.get(b.getIndex())));
			SignedClause sc = new SignedClause(); sc.addLiteral(sl1);sc.addLiteral(sl2);
			return sc;
		}
		else {
			System.out.println("ERREUR:ce n'est ni un évènement BI ni BS");
			System.out.println(ev.getNature());
			int c = 1/0;
			return null;
		}
		
	}
	public String toString() {
		if (this.relation.equals("<=")) {
			return var1.name + " <= " + var2.name;
		}
		return "";
	}
	
	public static void main(String[] args) {
		Variable v1 = new Variable("v1",1,0,10); Variable v2 = new Variable("v2",2,0,10);
		Variable v3 = new Variable("v3",3,0,10);
		Constraint cons = new ConstraintElementaire(v2, "<=", v3);
		ArrayList<SignedLiteral> cause = new ArrayList<SignedLiteral>(); cause.add(new SignedLiteral(v2,new DomainBitSet(1,5)));
		//evenement ev = new evenement(v1, cons, new DomainBitSet(2,8), new DomainBitSet(2,5), "ff", cause, 3);
		//SignedClause sc = explain(ev);
		//System.out.println(sc);
		
	}
	@Override
	public boolean isConsistant() {
		// TODO Auto-generated method stub
		if (relation.equals("<=")) {
			if (var1.getInf() > var2.getSup()) {
				return false;
			}
			return true;
		}
		return false;
	}
}
	
	
	
	

