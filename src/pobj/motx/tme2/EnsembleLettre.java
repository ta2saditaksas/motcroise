package pobj.motx.tme2;
import java.util.ArrayList;
import java.util.List;

public class EnsembleLettre {
	private List<Character> lettres  = new ArrayList<>();
	
	/** ajoute une lettre si elle n'est pas deja presnete da s la liste */
	public void add(char c) {
		c= Character.toLowerCase(c); 
		if (!lettres.contains(c)) {lettres.add(c);}
		
	}
	
	/** verifie si la lettre est dasn la liste */
	public boolean contains(char c) {
		c= Character.toLowerCase(c); 
		return lettres.contains(c);
	}
	
	/** nombre de lettres disctinctes */
	public int size() { return lettres.size();}
	
	/**
	 * calcule l'intersection de deux EnsembleLEttre
	 * @param e
	 * @return l'intersection des deux ensmbles
	 */
	public EnsembleLettre intersect (EnsembleLettre e ) {
		EnsembleLettre i = new EnsembleLettre();
		for(Character c : lettres) {
			if (e.contains(c)) {
				i.add(c);
			}
		}
		return i ;
	}
	
}

