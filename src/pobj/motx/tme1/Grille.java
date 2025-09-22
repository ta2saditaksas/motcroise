package pobj.motx.tme1;


public class Grille {

	private Case[][] cases ; 
	
	public Grille(int hauteur , int largeur) {
		cases = new Case[hauteur][largeur] ; 
		
		for (int i = 0 ;  i < hauteur ; i++) {
			for (int j = 0 ; j <largeur ; j++) {
				cases[i][j] = new Case(i,j,' ');
			}
		}
	}
	
	public Case getCase(int lig , int col) {
		return cases[lig][col];
	}
	
	public String toString() {
		return GrilleLoader.serialize(this, false);
	}
	
	
	public int nbLig() { return cases.length ;  }
	
	public int nbCol() {return  cases[0].length ; }
	
	public Grille copy() {
		
		Grille g = new Grille(nbLig(), nbCol()); 
		for (int i = 0 ;  i < nbLig() ; i++) {
			for (int j = 0 ;  j < nbCol() ; j++) {
				//Case c = this.getCase(i, j).setChar();
				//g.cases[i][j] = new Case(c.getLig(), c.getCol(), c.getChar()); 
				g.getCase(i,j).setChar(this.getCase(i, j).getChar()) ;
			}
		}
		return g; 
	}
	
	
	
}
