package pobj.motx.tme3.csp;
import pobj.motx.tme2.GrillePotentiel;

public class CroixContrainte implements IContrainte{
  
	private int m1, m2, c1, c2 ;
	public CroixContrainte(int m1, int m2, int c1, int c2) {
		this.c1 = c1; 
		this.c2 = c2; 
		this.m1 = m1; 
		this.m2 = m2; 
	}
	
	public int reduce(GrillePotentiel grille ) {
		
		return 0; 
	}
}
