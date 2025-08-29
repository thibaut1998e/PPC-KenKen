package definition;

public class ContrainteExam2019 implements Constraint {
	private Variable m;
	private Variable x;
	private Variable y;
	@Override
	public Variable[] getVars() {
		// TODO Auto-generated method stub
		Variable[] vars = new Variable[3];
		vars[0] = x;
		vars[1] = y;
		vars[2] = m;
		return vars;
	}

	public ContrainteExam2019(Variable x, Variable y, Variable m) {
		super();
		this.m = m;
		this.x = x;
		this.y = y;
	}

	@Override
	public void filtrer(Csp csp) {
		boolean bm = false;
		boolean bx = false;
		boolean by = false;
		// m <= max(m) ==> x <= max(m) && y<= max(m)
		if (x.getSup()>m.getSup()) {
			x.setDomain(new DomainBitSet(x.getInf(), m.getSup()));
			bx = true;
		}
		if (y.getSup()>m.getSup()) {
			y.setDomain(new DomainBitSet(y.getInf(), m.getSup()));
			by = true;
		}
		// x>=min(x) && y >= min(y) ==> m >= max(min(x), min(y))
		if (m.getInf() < max(x.getInf(), y.getInf())) {
			m.setDomain(new DomainBitSet(max(x.getInf(), y.getInf()), m.getSup()));
			bm = true;
		}
		if (m.getSup()> max(x.getSup(), y.getSup())) {
			m.setDomain(new DomainBitSet(m.getInf(), max(x.getSup(), y.getSup())));
			bm = true;
		}
		if (m.getInf() > x.getSup() && y.getInf() < m.getInf()) {
			y.setDomain(new DomainBitSet(m.getInf(), y.getSup()));
			by = true;
		}
		if (m.getInf() > y.getSup() && x.getInf() < m.getInf()) {
			x.setDomain(new DomainBitSet(m.getInf(), x.getSup()));
			bx = true;
		}
		if (bx) {
			csp.propager(x, this);
		}
		if (by) {
			csp.propager(y, this);
		}
		if (bm) {
			csp.propager(m, this);
		}
		
		
		
	}
	
	public static int max(int a, int b) {
		if (a >= b) {
			return a;
		}
		return b;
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
