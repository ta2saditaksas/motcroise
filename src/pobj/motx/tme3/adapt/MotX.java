package pobj.motx.tme3.adapt;

import pobj.motx.tme3.csp.ICSP;
import pobj.motx.tme3.csp.IVariable;
import pobj.motx.tme1.Emplacement;

import pobj.motx.tme3.GrilleContrainte;

import java.util.ArrayList;
import java.util.List;

public class MotX implements ICSP {

    private GrilleContrainte grille;
    private List<IVariable> vars;

    /**
     * creer le problème CSP associee a une grille
     */
    public MotX(GrilleContrainte gc) {
        this.grille = gc;
        this.vars = new ArrayList<>();

        // creer une variable par emplacement de mot qui contient au moins une case vide
        for (int i = 0; i < gc.getGrillePlaces().getPlaces().size(); i++) {
            Emplacement e = gc.getGrillePlaces().getPlaces().get(i);
            if (hasCaseVide(e)) {
                vars.add(new DicoVariable(i, gc));
            }
        }
    }

    @Override
    public List<IVariable> getVars() {
        return vars;
    }

    @Override
    public boolean isConsistent() {
        return !grille.isDead();
    }

    @Override
    public ICSP assign(IVariable vi, String val) {
        if (!(vi instanceof DicoVariable)) return this;

        DicoVariable v = (DicoVariable) vi;
        GrilleContrainte newGrille = v.getGrille().fixer(v.getIndex(), val);

        return new MotX(newGrille);
    }

    private boolean hasCaseVide(Emplacement e) {
        for (int i = 0; i < e.size(); i++) {
            if (e.getCase(i).isVide()) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return grille.toString();
    }
   
}