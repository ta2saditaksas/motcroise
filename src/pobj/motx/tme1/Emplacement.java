package pobj.motx.tme1;
import java.util.ArrayList ; 
import java.util.List ; 


/**
 * 
 */
public class Emplacement {
	
	private List<Case> cases ;
	
	public Emplacement() {
		this.cases = new ArrayList<>();
	}
	
	public void add(Case e) { cases.add(e);}
	
	public int size() { return cases.size();}
	
	public Case getCase(int i) { return cases.get(i); }
	
	public String toString() {
		StringBuilder s = new StringBuilder();
		for (Case c : cases) {
			s.append(c.getChar());
		}
		return s.toString();
	}
	

	
}
