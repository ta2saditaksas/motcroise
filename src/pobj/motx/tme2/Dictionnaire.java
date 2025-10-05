package pobj.motx.tme2;

//import pobj.motx.tme2.EnsembleLettre;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.ArrayList;
import java.util.List;

/**
 * Un ensemble de mots.
 *
 */
public class Dictionnaire {

	// stockage des mots
	private List<String> mots = new ArrayList<>();

	/**
	 * Ajoute un mot au Dictionnaire, en dernière position.
	 * @param mot à ajouter, il sera stocké en minuscules (lowerCase)
	 */
	public void add(String mot) {
		mots.add(mot.toLowerCase());
		
	}

	/**
	 * Taille du dictionnaire, c'est à dire nombre de mots qu'il contient
	 * @return la taille
	 */
	public int size() {
		return mots.size();
	}
	
	/**
	 * acces au i-eme mot du dictionnaire
	 * @param i l'index du mot recherche compris entre 0 et size-1.
	 * @return le mot à cet index
	 */
	public String get(int i) {
		return mots.get(i);
	}

	/**
	 * Rend une copie de ce Dictionnaire.
	 * @return une copie identique de ce Dictionnaire
	 */
	public Dictionnaire copy () {
		Dictionnaire copy = new Dictionnaire();
		copy.mots.addAll(mots);
		return copy;
	}

	/**
	 * Retire les mots qui ne font pas exactement "len" caractères de long.
	 * Attention cette opération modifie le Dictionnaire, utiliser copy() avant de filtrer pour ne pas perdre d'information.
	 * @param len la longueur voulue 
	 * @return le nombre de mots supprimés
	 */
	public int filtreLongueur(int len) {
		List<String> cible = new ArrayList<>();
		int cpt=0;
		for (String mot : mots) {
			if (mot.length() == len)
				cible.add(mot);
			else
				cpt++;
		}
		mots = cible;
		return cpt;
	}

	
	@Override
	public String toString() {
		if (size() == 1) {
			return mots.get(0);
		} else {
			return "Dico size =" + size();
		}
	}
	
	
	/**
	 * supprime tous les mots qui n'i=ont pas de carac c en position i
	 * @param c lettre imposee
	 * @param i position dan sle mot
	 * @return le nombre de mots supprimes
	 */
	public int filtreParLettre(char c, int i) {
	    int avant = mots.size();
	    mots.removeIf(s -> s.length() <= i || Character.toLowerCase(s.charAt(i)) != c);
	    return avant - mots.size();
	}
	
	
	/**
	 * charge un dictionnaire depuis un ficher texte
	 * @param path cheimin du ficher a lire
	 * @return un dictionnaire contenant tous les mots lus
	 */
	public static Dictionnaire loadDictionnaire(String path) {
		Dictionnaire d = new Dictionnaire();
	    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
	        for (String line = br.readLine(); line != null; line = br.readLine()) {
	            d.add(line); 
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    return d;

    }
	
	/**tme3
	 * parcourt tout les mots du dictionnire et collecte les lettres differentes qu'on a a la pos i
	 * @param i
	 * @return
	 */
	public EnsembleLettre charAt(int i) {
		EnsembleLettre e = new EnsembleLettre();
		if (mots.isEmpty()) return e ;
		for (String c : mots) {
			if (c.length()>i) e.add(Character.toLowerCase(c.charAt(i)));
		}
		return e ;
	}
	
	/**tme3
	 * ne garde que les mots qui ont la lettre a la pos i et retourne le nomre de motq supprimés
	 * @param e 
	 * @param i
	 * @return
	 */
	public int filtreParEnsemble(EnsembleLettre e , int i) {
		int prec = mots.size();
		List<String> cible = new ArrayList<>(mots.size());
        for (String s : mots) {
            if (s.length() > i && e.contains(Character.toLowerCase(s.charAt(i)))) {
                cible.add(s);
            }
        }
        mots = cible;
        return (prec - mots.size());
	}
	
	
	/**
	 * 
	 * @return la liste complte des mots du dictionnaire
	 */
	public List<String> getMots() {
	    return mots;
	}
	
}
