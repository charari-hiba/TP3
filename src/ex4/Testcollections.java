package ex4;

import java.util.HashSet;
import java.util.LinkedList;

public class Testcollections {

	public static void main(String[] args) {
		LinkedList<Etudiant>l=new LinkedList<>();

		Etudiant e1=new Etudiant(1,"hiba");
		e1.addnote(20);
		Etudiant e2=new Etudiant(2,"mia");
		e2.addnote(15);
		Etudiant e3=new Etudiant(3,"reda");
		e3.addnote(17);
		Etudiant e4=new Etudiant(4,"asmaa");
		e4.addnote(8);
		Etudiant e5=new Etudiant(4,"asmaa");
		e5.addnote(8);
		
		l.add(e1);
		l.add(e2);
		l.add(e3);
		l.add(e4);
		l.add(e5);
		
		System.out.println("linkedlist des etudiants :");
		for(Etudiant e:l) {
			System.out.println(e);
		}
		
		HashSet<Etudiant>hsetudiant=new HashSet<>(l);
		
		System.out.println("");
		System.out.println("hashset des etudiants :");
		for(Etudiant e:hsetudiant) {
			System.out.println(e);
		}
		
	}

}
