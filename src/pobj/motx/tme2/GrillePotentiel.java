package pobj.motx.tme2;


import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Case; 


public class GrillePotentiel {
	
	private GrillePlaces grille ;
	private Dictionnaire dicoComplet ; 
	private List<Dictionnaire> motsPot = new ArrayList<>() ;
	
	/**
	 * construit les domaines pour chaque emplacement copie du dictionnaire
	 *filtre par longueur de l'emplacement 
	 * @param grille
	 * @param dicoComplet
	 */
	public GrillePotentiel(GrillePlaces grille, Dictionnaire dicoComplet){
		this.grille = grille ;
		this.dicoComplet = dicoComplet ; 
		
		for (Emplacement e : grille.getPlaces()) {
	          Dictionnaire d = dicoComplet.copy();
	          
	          d.filtreLongueur(e.size());//filtrage par longueur

	          //  raffinement par lettres deja placees
	          for (int pos = 0; pos < e.size(); pos++) {
	        	  Case c = e.getCase(pos);
	        	  // si la case n'est pas vide eet n'est pas pleine (mur), alors elle contient une lettre
	        	  if (!c.isVide() && !c.isPleine()) {
	        		  char ch = c.getChar();    // lettre déjà placée
	        		  d.filtreParLettre(ch, pos);
	        	  }
	          }

	      motsPot.add(d);
		 }
    }
	
	
	/**
	accesseur au domaine de chaquz emplacement de la grille 
	 */
	public List<Dictionnaire> getMotsPot(){
		return motsPot ; 
	}
	
	
	/**
	 *  vria si au moins un emplacment a un domaine vide 
	 */
	public boolean isDead() {
		for(Dictionnaire d : motsPot) {
			if(d.size()==0) return true ; 
		}
		return false ; 
	}
	
	
	
	/*public String toString() {
		StringBuilder s = new StringBuilder("grille potentirl : \n");
		for (int i = 0; i < motsPot.size(); i++) {
			s.append(i).append(" : ").append(motsPot.get(i).size()).append( " mots \n") ; 
		}
		
		return s ; 
	}*/
	
	
	/**
	 * 
	 * @param m
	 * @param soluce
	 * @return
	 */
	
	public GrillePotentiel fixer(int m, String soluce) {
		
		// fixer le mot soluce dans l'emplacement m de la grille actuelle
	    GrillePlaces g2 = grille.fixer(m, soluce);

	    // creer une nouvelle GrillePotentiel basee sur cette nouvelle grille
	    return new GrillePotentiel(g2, dicoComplet);
	}
	
	public GrillePlaces getGrillePlaces() {return grille ;}
	
	public Dictionnaire getDicoComplet() {return dicoComplet ;}
}
