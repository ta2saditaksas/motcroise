package pobj.motx.tme3.csp;
import java.util.List;
public interface ICSP {
	
	/*
	 * retourne la liste des variables du pb
	 */
	List<IVariable> getVars() ;
	
	/*
	 * indique sile pb est encoer coherent(aucun domaine vide)
	 */
	boolean isConsistent();
	
	/*
	 * retourne un nv pb identique au pred
	 * la variable vi a ete fiixee a ala valeur val
	 */
	ICSP assign(IVariable vi, String val) ; 
}
