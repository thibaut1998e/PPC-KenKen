package definition;



/**
 * Created by IntelliJ IDEA.
 * User: xlorca
 */
public interface Constraint {

    // Retourne les variables de la contrainte
    public Variable[] getVars();

    

    
    public void filtrer(Csp csp);
    
    
    // Une condition necessaire a la satisfaction de la contrainte :
    // retourne vrai ssi il existe encore un tuple satisfaisant la contrainte
    public boolean isConsistant();
    
    public SignedClause explain(evenement ev);
    
    


}
