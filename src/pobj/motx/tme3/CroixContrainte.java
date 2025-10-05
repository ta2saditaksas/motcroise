package pobj.motx.tme3;

import pobj.motx.tme2.GrillePotentiel;
import pobj.motx.tme2.EnsembleLettre;
import pobj.motx.tme2.Dictionnaire;


public class CroixContrainte implements IContrainte{
  
	private int m1, m2, c1, c2 ;
	/**
	 *  croitsemetn eentre (m1,c1) et (m2, c2) 
	 * @param m1 indice du premier emplacemtn 
	 * @param c1 indice de la caase dans le premier emplacemnt
	 * @param m2 indice du 2e emplacment
	 * @param c2 indice de la case du croisment dans le 2e emplacemenr
	 */
	public CroixContrainte(int m1, int c1, int m2, int c2) {
		this.c1 = c1; 
		this.c2 = c2; 
		this.m1 = m1; 
		this.m2 = m2; 
	}
	
	/**
	 * modifie la grille et retourne le nombre total de mots filtrés 
	 */
	public int reduce(GrillePotentiel grille ) {
		
		Dictionnaire  d1 = grille.getMotsPot().get(m1);// on recupere le dico des mots possibles pour m1
		Dictionnaire  d2 = grille.getMotsPot().get(m2);
		
		EnsembleLettre l1 = d1.charAt(c1); //lettres possibles a lindex de la case de croisement
		EnsembleLettre l2 = d2.charAt(c2);
		
		EnsembleLettre intersection = l1.intersect(l2) ;
		
		
		
        
		//compter le nombre de mots supp total
		/*int tot = 0 ;
		if(l1.size() >intersection.size()) {
			tot += d1.filtreParEnsemble(intersection, c1) ;
		}
		
		if(l2.size() >intersection.size()) {
			tot += d2.filtreParEnsemble(intersection, c2) ;
		}
		*/
		 int nb = 0;
		    nb += d1.filtreParEnsemble(intersection, c1);
		    nb += d2.filtreParEnsemble(intersection, c2);

		return nb ;
	}
	
	public boolean equals(Object o) {
	    if (!(o instanceof CroixContrainte)) return false;
	    CroixContrainte cc = (CroixContrainte) o;
	    return m1 == cc.m1 && c1 == cc.c1 && m2 == cc.m2 && c2 == cc.c2;
	}
}

