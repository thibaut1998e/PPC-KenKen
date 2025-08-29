package definition;

public class BooleanVar extends Variable {

	public BooleanVar(String name, int idx) {
		super(name, idx, 0, 1);
		// TODO Auto-generated constructor stub
	}
	
	//retourne vrai si la variable vaut 1 faux sinon
	public boolean get() {
		if (this.isInstantiated()) {
			if (this.getValue()==1) {
				return true;
			}
			return false;
		}
		System.out.println("ERREUR : la variable booleenne n'est pas instanciée");
		int a = 1/0;
		return false;
	}

}
