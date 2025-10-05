package pobj.motx.tme3.adapt;

import java.util.List;
import pobj.motx.tme3.csp.IVariable;
import pobj.motx.tme3.GrilleContrainte;

public class DicoVariable implements IVariable {
    private int index;
    private GrilleContrainte grille;

    /**
     *
     * @param index indice de l'emplacement dans la grille
     * @param grille la grille contrainte associee
     */
    public DicoVariable(int index, GrilleContrainte grille) {
        this.index = index;
        this.grille = grille;
    }

    public int getIndex() {
        return index;
    }

    public GrilleContrainte getGrille() {
        return grille;
    }

    /**
     * Le domaine de la variable = tous les mots possibles pour cet emplacement
     */
    @Override
    public List<String> getDomain() {
        return grille.getMotsPot().get(index).getMots();
    }

    @Override
    public String toString() {
        return "Var[" + index + "] (" + getDomain().size() + " mots possibles)";
    }
}
