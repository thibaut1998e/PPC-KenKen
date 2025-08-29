package Tests;
import search.*;

import java.util.ArrayList;

import definition.*;
public class Chantier {
	public static void main(String[] args) {
		Variable t1 = new Variable("t1",1,1,10);
		Variable t2 = new Variable("t2",2,3,7);
		Variable t3 = new Variable("t3",3,5,15);
		Variable t4 = new Variable("t4",4,4,10);
		Variable t5 = new Variable("t5",5,6,8);
		Variable t6 = new Variable("t6",6,6,12);
		Variable t7 = new Variable("t7",7,4,12);
		Variable t8 = new Variable("t8",8,2,10); Variable t9 = new Variable("t9",9,4,8); Variable t10 = new Variable("t10",10,3,8);
		 ArrayList<Variable> vars = new  ArrayList<Variable>();
		vars.add(t1);vars.add(t2);vars.add(t3);vars.add(t4);vars.add(t5);vars.add(t6);/*vars[6]=t7;vars[7]=t8;vars[8]=t9;vars[9]=t10;*/
		Constraint c1 = new ConstraintElementaire(t1,"<=",t2);
		Constraint c2 = new ConstraintElementaire(t2,"<=",t5);
		Constraint c3 = new ConstraintElementaire(t5,"<=",t6);
		Constraint c4 = new ConstraintElementaire(t3,"<=",t5);
		Constraint c5 = new ConstraintElementaire(t1,"<=",t3);	Constraint c18 = new ConstraintElementaire(t7,"<=",t10);
		Constraint c6 = new ConstraintElementaire(t3,"<=",t4);	Constraint c17 = new ConstraintElementaire(t8,"<=",t9);
		Constraint c7 = new ConstraintElementaire(t4,"<=",t6);  Constraint c16 = new ConstraintElementaire(t3,"<=",t8);
		Constraint c8 = new ConstraintElementaire(t2,"<=",t4); Constraint c15 = new ConstraintElementaire(t9,"<=",t1);
		Constraint c9 = new ConstraintElementaire(t1,"<=",t6); Constraint c10 = new ConstraintElementaire(t6,"<=",t1);
		Constraint c11 = new ConstraintElementaire(t2,"<=",t3); Constraint c12 = new ConstraintElementaire(t3,"<=",t6);
		Constraint c13 = new ConstraintElementaire(t5,"<=",t4); Constraint c14 = new ConstraintElementaire(t2,"<=",t6);
		ArrayList<Constraint> cons = new ArrayList<Constraint>();
		cons.add(c1);cons.add(c2);cons.add(c3);cons.add(c4);cons.add(c5);cons.add(c6);cons.add(c7);
		cons.add(c8); /*cons.add(c9);cons.add(c10); cons.add(c11); cons.add(c12); cons.add(c13); cons.add(c14);
		cons.add(c18); cons.add(c17); cons.add(c16); cons.add(c15);*/ 
		Csp csp = new Csp(vars,cons);
		Anticipation.initializeEvents(csp);
		VariablesMap hm = new VariablesMap(Anticipation.evenements);
		System.out.println(hm);
		
		
		
		System.out.println("nb_nouds" + Anticipation.j);
		System.out.println("nbsol"+Anticipation.nbSol);
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-1));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-2));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-3));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-4));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-5));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-6));
		System.out.println(csp.getConstraints().get(csp.getConstraints().size()-7));
		
		//Anticipation.printSolutions();
		
		//SimpleRetourArriere.backTracking(csp);
		System.out.println(SimpleRetourArriere.i);
		System.out.println(SimpleRetourArriere.nbSol);
		Anticipation.anticipation(csp, false, true);
		System.out.println(Anticipation.j);
		System.out.println(Anticipation.nbSol);
		
	}
}
