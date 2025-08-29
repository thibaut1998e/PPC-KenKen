package definition;

public class SegalXplusY implements Constraint {
	private Variable x;
	private Variable y;
	private Variable s;
	@Override
	
	
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[3];
		vars[0] = x; vars[1] = y; vars[2] = s;
		
		return vars;
	}
	
	public SegalXplusY(Variable x, Variable y, Variable s) {
		// TODO Auto-generated constructor stub
		this.x = x;
		this.y = y;
		this.s = s;
	}
	@Override
	public void filtrer(Csp csp) {
		// TODO Auto-generated method stub
		boolean bx = true; 
		boolean by = true; 
		boolean bs = true; 
		// x<=max(x) et y <= max(y) ==> s <= max(x) + max(y)
		// x>=min(x) et y >= min(y) ==> s >= min(x) + min(y)
		DomainBitSet domS = (DomainBitSet) s.getDomain().clone();
		java.util.BitSet bsS = domS.getValues();
		for (int i = bsS.nextSetBit(0); i >= 0; i = bsS.nextSetBit(i+1)) {
			if (i>x.getSup()+y.getSup() || i < x.getInf() + y.getInf()) {
				s.remValue(i);
				bs = true;
			}
			
		}
		
		// s <= max(s) et y >= min(y) ==> x <= max(s) - min(y)
		// s >= min(s) et y <= max(y) ==> x >= min(s) - max(y)
		DomainBitSet domX = (DomainBitSet) x.getDomain().clone();
		java.util.BitSet bsX = domX.getValues();
		for (int i = bsX.nextSetBit(0); i >= 0; i = bsX.nextSetBit(i+1)) {
			if (i>s.getSup()-y.getInf() || i < s.getInf() - y.getSup()) {
				x.remValue(i);
				bx = true;
			}
			
		}
		// s <= max(s) et x >= min(x) ==> y <= max(s) - min(x)
		// s >= min(s) et x <= max(x) ==> y >= min(s) - max(x)
		DomainBitSet domY = (DomainBitSet) x.getDomain().clone();
		java.util.BitSet bsY = domY.getValues();
		for (int i = bsY.nextSetBit(0); i >= 0; i = bsY.nextSetBit(i+1)) {
			if (i>s.getSup()-x.getInf() || i < s.getInf() - x.getSup()) {
				y.remValue(i);
				by = true;
			}
			
		}
		
		if (bs) {
			csp.propager(s, this);
		}
		if (bx) {
			csp.propager(x, this);
		}
		if (by) {
			csp.propager(y, this);
		}
		
		
		
		
	}
	@Override
	public boolean isConsistant() {
		// TODO Auto-generated method stub
		return false;
	}
	@Override
	public SignedClause explain(evenement ev) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
