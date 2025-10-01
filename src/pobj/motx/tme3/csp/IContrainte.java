package pobj.motx.tme3.csp;
import pobj.motx.tme2.GrillePotentiel;

public interface IContrainte {
	/*
	 * modifiela grille passée en argumetn et retourne le nombre total de mots filtrés 
	 */
	public int reduce (GrillePotentiel grille);
}
