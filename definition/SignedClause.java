package definition;

import java.util.ArrayList;

public class SignedClause implements Constraint{
	public ArrayList<SignedLiteral> literals = new ArrayList<SignedLiteral>();
	// represente la disjonction des literals de la liste
	
	public SignedClause(ArrayList<SignedLiteral> literals) {
		super();
		this.literals = literals;
	}
	
	public SignedClause() {
		this.literals = new ArrayList<SignedLiteral>();
	}
	
	
	
	public boolean contains(Variable var) {
		for (Variable v:this.getVars()) {
			if (var.equals(v)) {
				return true;
			}
		}
		return false;
	}
	
	// ajoute le literal lit à this, si la variable de lit est déja dans clause s'assure qu'il n'y 
		//ait pas 2 fois la meme variable
	public void addLiteral(SignedLiteral lit) {
		boolean b = true;
		for (int i=0;i<this.literals.size();i++) {
			if (literals.get(i).getVar().equals(lit.getVar())) {
				
				this.literals.add(SignedLiteral.union(lit.getVar(), 
								(DomainBitSet)lit.getDom(), (DomainBitSet)literals.get(i).getDom()));
				this.literals.remove(i);
				b = false;
			}
		}
		if (b) {
			this.literals.add(lit);
		}
	}
	// concatène this et cl
	public void addClause(SignedClause cl) {
		for (SignedLiteral lit:cl.literals) {
			this.addLiteral(lit);
		}
	}
	
	public String toString() {
		String res="(";
		for (SignedLiteral lit:literals) {
			res = res + lit.toString();
			res += " ou ";
		}
		return res+")";
	}
	// retourne un clause auquel on a retiré lit à partir de this
	public SignedClause RemoveLiteral(SignedLiteral lit) {
		SignedClause cl = new SignedClause(new ArrayList<SignedLiteral>());
		for (SignedLiteral l:this.literals) {
			if (!lit.eq(l)) {
				cl.addLiteral(l);
			}
		}
		return cl;
	}
	// supprime tous les signedclause contenant la variable var
	public SignedClause RemoveLiteral(Variable var) {
		SignedClause cl = new SignedClause(new ArrayList<SignedLiteral>());
		for (SignedLiteral l:this.literals) {
			if (!var.equals(l.getVar())) {
				cl.addLiteral(l);
			}
		}
		return cl;
	}
	
	//résout le clause this avec l'explication expl comme expliqué section2.2
	public SignedClause Resolve(SignedClause expl, Variable pivot) {
		boolean b1 = false;
		boolean b2 = false;
		SignedLiteral litPivotClause = null;
		SignedLiteral litPivotExpl = null;
		for (SignedLiteral lit: this.literals) {
			if (lit.getVar().equals(pivot)){
				b1=true;
				litPivotClause = lit;
			}
		}
		for (SignedLiteral lit: expl.literals) {
			if (lit.getVar().equals(pivot)) {
				b2=true;
				litPivotExpl = lit;
			}
		}
		if (!(b1&&b2)) {
			System.out.println("la variable pivot n'est pas dans expl ou pas dans this");
			int a = 1/0;
		}
		
		SignedClause X = this.RemoveLiteral(litPivotClause);
		SignedClause Y = expl.RemoveLiteral(litPivotExpl);
		SignedLiteral Z = SignedLiteral.intersection(
				pivot, (DomainBitSet)litPivotClause.getDom(), (DomainBitSet)litPivotExpl.getDom());
		X.addClause(Y);
		X.addLiteral(Z);
		return X;
		
	}
	
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[this.literals.size()];
		for (int i=0;i<this.literals.size();i++) {
			vars[i] = this.literals.get(i).getVar();
		}
		return vars;
	}
	public boolean isConsistant() {
		for (SignedLiteral lit: this.literals) {
			if ( ((DomainBitSet)lit.getDom()).intersection((DomainBitSet)lit.getVar().getDomain()).size() > 0 ) {
				return true;
			}
		}
		return false;
	}
	
	
	
	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		
		int i=0; //compte les litéraux vrais 
		int j=0; // repère la position du dernier litéral vrai
		
		for (int k=0;k<literals.size();k++) {
			if (literals.get(k).isConsistant()) {
				i++;
				j=k;
			}
		}
		if (i<=1) {
			SignedLiteral lit = literals.get(j); // recupère le litéral vrai si il i=1 choisit le premier litéral si aucun n'est vrai
			// si le domaine de la variable n'est pas inclus dans le domaine du litéral, alors le dom de v est modifié
			lit.filtrer(csp);
		}
	}
	
	
	public static void main(String[] args) {
		Variable a = new Variable("a",1,2,8);
		Variable b = new Variable("b",2,3,7);
		Variable c = new Variable("c",3,4,8);
		DomainBitSet dom1 = new DomainBitSet(1,4); DomainBitSet dom2 = new DomainBitSet(5,8);
		
		SignedLiteral l1 = new SignedLiteral(a,dom2); SignedLiteral l2 = new SignedLiteral(c,dom2);
		SignedLiteral l3 = new SignedLiteral(b,dom1); SignedLiteral l4 = new SignedLiteral(c,dom1);
		SignedLiteral l5 = new SignedLiteral(b,dom2);
		SignedClause cl1 = new SignedClause(); cl1.addLiteral(l1); cl1.addLiteral(l2);
		SignedClause cl2 = new SignedClause(); cl2.addLiteral(l3); cl2.addLiteral(l4);
		System.out.println(cl1);
		System.out.println(cl2);
		SignedClause cl3 = cl2.Resolve(cl1, c);
		System.out.println(cl3);
		SignedClause cl4 = new SignedClause(); cl4.addLiteral(l1); cl4.addLiteral(l5);
		System.out.println(cl4);
		System.out.println(cl4.Resolve(cl3, b));
		
		
		
	}
	public  SignedClause explain(evenement ev) {
		// TODO Auto-generated method stub
		SignedClause cl = (SignedClause) ev.getCons();
		SignedClause res = cl.RemoveLiteral(ev.getVar());
		res.addLiteral(new SignedLiteral(ev.getVar(), ev.getDomAp()));
		return res;
		
		
		
	}
	
}
