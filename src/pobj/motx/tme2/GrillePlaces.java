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
/**
 * explore la grille pour detecter tous les emplacements de mots
 * d'abors horizontaux (lignes coissantes,puis colonnes croissantes de chaque case)
 * puiss verticaux (colonnes croissantes puiss ligne croissantes de chaque case )
 * @param grille
 */
		public GrillePlaces(Grille grille) {
			this.grille = grille ;
			// horizontaux ( parcourir chaque ligne)
			for (int i = 0 ; i < grille.nbLig(); i++) {
				cherchePlaces(getLig(i)) ; 
			}
			
			nbHorizontal = places.size(); // le nombre d'hrizontaux est la taille de la liste 
			
			// verticaux ( parcourir chaque colonne)
			for (int i = 0 ; i < grille.nbCol(); i++) {
				cherchePlaces(getCol(i)) ; 
			}
		}
		 
		
		/** retourne la liste des emplacements detectes**/
		public List<Emplacement> getPlaces(){
			return places;
		}
		
		
		/** retourne le nombre d'emplacements horozontaux**/
		public int getNbHorizontal() {
			return  nbHorizontal ; 
		}
		
		
		/** affiche les emplacements de mots detectes de facon lisible */
		public String toString() {
			StringBuilder s = new StringBuilder();
			int i = 0 ; 
			for(Emplacement e : places) {
				s.append(i++).append(": ").append(e.toString()).append("\n");
			}
			return s.toString();
		}
		
		
		/** retourne les cases qui constitunet une ligne (pour cela on parcours les colonnes pour afficher les cases de la ligne ) **/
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
		
		
		/**
		 * 
		 * @param cases 
		 */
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
		
		
		/**
		 * retourne une nouvelle Grilleplaces ou l'emplacmetn m esr rempli par soluce
		 * @param m indice de l'emplacement dan s places
		 * @param soluce mot a palcer
		 * @return
		 */
		public GrillePlaces fixer(int m,String soluce) {
			Emplacement e = places.get(m); //on recupere l'emplacment de m dnas places
	       
	        //  copie de la grille
	        Grille g2 = grille.copy();

	        //  pose des lettres dans la copie
	        for (int i = 0; i < e.size(); i++) { // parcours de toutes les cases de l'emplacment 
	            Case c = e.getCase(i);
	            int lig = c.getLig();
	            int col = c.getCol();
	            g2.getCase(lig, col).setChar(soluce.charAt(i));
	        }

	        //  nouvelle GrillePlaces 
	        return new GrillePlaces(g2);
		}
}
