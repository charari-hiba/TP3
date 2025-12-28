package ex5;

import java.util.Map;
import java.util.TreeMap;

import ex4.Etudiant;

public class TestCollections {

	public static void main(String[] args) {
		TreeMap <Integer,Etudiant>t=new TreeMap<>();
		
		Etudiant e1=new Etudiant(1,"hiba");
		e1.addnote(20);
		Etudiant e2=new Etudiant(2,"ahlam");
		e2.addnote(15);
		Etudiant e3=new Etudiant(3,"nouhaila");
		e3.addnote(17);
		
		t.put(e1.getmatricule(),e1);
		t.put(e2.getmatricule(),e2);
		t.put(e3.getmatricule(),e3);

		System.out.println("etudiants triees en matricule :");
		for(Map.Entry<Integer,Etudiant>entry:t.entrySet()) {
			System.out.println("key matricule :"+entry.getKey()+" , value etudiant :"+entry.getValue());
		}
	}

}
