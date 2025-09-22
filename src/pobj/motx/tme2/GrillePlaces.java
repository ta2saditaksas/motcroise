package pobj.motx.tme2;

import java.util.ArrayList;
import java.util.List;

import pobj.motx.tme1.Grille;
import pobj.motx.tme1.Emplacement;
import pobj.motx.tme1.Case;

public class GrillePlaces {
	
		private List<Emplacement> places = new ArrayList<>() ;
		private int nbHorizontal = 0 ;
		private Grille grille ; 

		public GrillePlaces(Grille grille) {
			this.grille = grille ;
			// horizontaux ( parcourir chaque ligne)
			for (int i = 0 ; i < grille.nbLig(); i++) {
				cherchePlaces(getLig(i)) ; 
			}
			
			nbHorizontal = places.size();
			
			// verticaux ( parcourir chaque colonne)
			for (int i = 0 ; i < grille.nbCol(); i++) {
				cherchePlaces(getCol(i)) ; 
			}
		}
		 
		/** retourne la liste des emplacements detectés**/
		public List<Emplacement> getPlaces(){
			return places;
		}
		
		/** retourne le nombre d'emplacements horozontaux**/
		public int getNbHorizontal() {
			return  nbHorizontal ; 
		}
		
		public String toString() {
			StringBuilder s = new StringBuilder();
			int i = 0 ; 
			for(Emplacement e : places) {
				s.append(i++).append(": ").append(e.toString()).append("\n");
			}
			return s.toString();
		}
		
		/** retourne les cases qui constitunet une ligne **/
		private List<Case> getLig (int lig){
			List<Case> l = new ArrayList<>();
			for (int i = 0 ; i < grille.nbCol(); i++) {
				l.add(grille.getCase(lig,i));
			}
			return l ;
			
		}
		
		/** retourne les cases qui constitunet une colonne **/
		private List<Case> getCol (int col) {
			List<Case> l = new ArrayList<>();
			for (int i = 0 ; i < grille.nbLig(); i++) {
				l.add(grille.getCase(i,col));
			}
			return l ;
		}
		
		private void cherchePlaces(List<Case> cases) {
			Emplacement courant = new Emplacement();
	        for (Case c : cases) {
	            if (!c.isPleine()) {
	                courant.add(c);
	            } else {
	                if (courant.size() >= 2) places.add(courant);
	                courant = new Emplacement();
	            }
	        }
	        if (courant.size() >= 2) places.add(courant);
		}
}
