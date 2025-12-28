package ex1_ex2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Testlist {

	public static void main(String[] args) {
		
		List<Personne> p=new ArrayList<Personne>(5);

		Personne P1=new Personne("hiba",20);
		Personne P2=new Personne("reda",16);
		Personne P3=new Personne("soumia",24);
		Personne P4=new Personne("ghita",21);
		Personne P5=new Personne("aya",22);
		
		p.add(P1);
		p.add(P2);
		p.add(P3);
		p.add(P4);
		p.add(P5);
	
		System.out.println("list non triee :"+p);
		
		Collections.sort(p);
		System.out.println("list triee :"+p);
		
		System.out.println("l'objet existe ? "+p.contains(P1));
		
		p.remove(P3);
		System.out.println("list apres suppression :"+p);
		
	}

}
