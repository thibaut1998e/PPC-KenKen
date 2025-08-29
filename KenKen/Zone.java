package KenKen;

import java.util.ArrayList;

public class Zone {
	private ArrayList<Case> cases;
	private String operateur; // ("-", "/" , "*" ou "+")
	private int valeur;
	public Zone(ArrayList<Case> cases, String operateur, int valeur) {
		super();
		this.cases = cases;
		this.operateur = operateur;
		this.valeur = valeur;
	}
	// ex d'objectif : 5/, 10*, 10+ : un entier suivi d'un opérateur
	public Zone() {
		// TODO Auto-generated constructor stub
		this.valeur = 0;
		this.operateur = "";
		this.cases = new ArrayList<Case>();
	}
	public void addCase(Case c) {
		cases.add(c);
	}
	
	public ArrayList<Case> getCases() {
		return cases;
	}
	public void setCases(ArrayList<Case> cases) {
		this.cases = cases;
	}
	public String getOperateur() {
		return operateur;
	}
	public void setOperateur(String operateur) {
		this.operateur = operateur;
	}
	public int getValeur() {
		return valeur;
	}
	public void setValeur(int valeur) {
		this.valeur = valeur;
	}
	
	
	
}
