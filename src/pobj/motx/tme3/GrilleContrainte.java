package pobj.motx.tme3;
import pobj.motx.tme2.Dictionnaire;
import pobj.motx.tme2.GrillePlaces;
import pobj.motx.tme2.GrillePotentiel;
import java.util.ArrayList;
import java.util.List;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Case;

public class GrilleContrainte extends GrillePotentiel {
	
	private final List<IContrainte> contraintes = new ArrayList<>() ;
	/**
	 * contruit le grille contrzinte est detecte toutes les contraintes de croisement
	 * @param grille
	 * @param dicoComplet
	 */
	public GrilleContrainte(GrillePlaces grille, Dictionnaire dicoComplet) {
		super(grille,dicoComplet);
		detecterContraintes();
		propage();
	}
	
	/**
	 * 
	 * @return la liste des contriantes 
	 */
	public List<IContrainte> getContraintes(){return contraintes; }
	
	/**
	 * reperer tous les croisements entre un mot horizontal et vertical
	 * chaque croisement crree une contrainte
	 * on stokc les contraintes dans la liste 'contraintes'
	 */
	private void detecterContraintes() {
		
		//liste ordonnee des emplacemtns horizontaux puis verticaux
        List<Emplacement> places = getGrillePlaces().getPlaces();
        // nombre d'emplacements horizontaux dans cette liste 
        int nbH = getGrillePlaces().getNbHorizontal();

        for (int i = 0; i < nbH; i++) { // pour chaque mot horizontal
            Emplacement horiz = places.get(i);
            for (int j = nbH; j < places.size(); j++) { // pour chaque mot vertical
                Emplacement vert = places.get(j);

                for (int c1 = 0; c1 < horiz.size(); c1++) {
                    for (int c2 = 0; c2 < vert.size(); c2++) {
                        Case ch = horiz.getCase(c1);
                        Case cv = vert.getCase(c2);
                        if (ch == cv && ch.isVide()) {
                            contraintes.add(new CroixContrainte(i, c1, j, c2));
                        }
                    }
                }
            }
        }
    }
	
	
	
	public GrilleContrainte fixer(int m, String soluce) {
        GrillePlaces gp = getGrillePlaces().fixer(m, soluce);
        return new GrilleContrainte(gp, getDicoComplet());
    }
	
	
	/*
	 * 
	 */
	private boolean propage() {
        while (true) {
            int total = 0;
            for (IContrainte c : contraintes)//pour chaque contrainte
                total += c.reduce(this); //applqiue chaque contrainte

            if (isDead()) return false;//un ot na plsu aucun canididta donc grille irréalisable
            if (total == 0) return true;//aucune supp donc stablilité
        }
    } 
	
}
