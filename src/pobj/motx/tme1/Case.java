package pobj.motx.tme1;

/**
 * 
 */
public class Case {
	private int lig ;
	private int col ; 
	private char c ; 
	
	public Case( int lig , int col, char car) {
		this.lig = lig ; 
		this.col = col ; 
		this.c = car ; 
	}
	
	public int getCol() {return col;}
	
	public int getLig() {return lig ; }
	
	public char getChar() {return c ; }
	
	public void setChar(char c ) { this.c = c ; }
	
	public boolean isVide() { return this.c ==' ' ; }

	public boolean isPleine() { return this.c == '*' ;}
}
	
