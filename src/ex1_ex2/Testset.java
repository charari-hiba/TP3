package ex1_ex2;


import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Testset {

	public static void main(String[] args) {
		Set<Personne> ph=new HashSet<Personne>();
		Set<Personne> pt=new TreeSet<Personne>();
		
		Personne P1=new Personne("hiba",20);
		Personne P2=new Personne("reda",16);
		Personne P3=new Personne("soumia",24);
		Personne P4=new Personne("soumia",24);
		Personne P5=new Personne("hiba",20);
		
		ph.add(P1);
		ph.add(P2);
		ph.add(P3);
		ph.add(P4);
		ph.add(P5);
		
		pt.add(P1);
		pt.add(P2);
		pt.add(P3);
		pt.add(P4);
		pt.add(P5);
		
		System.out.println("Avec hashset :"+ph);
		System.out.println("");
		System.out.println("Avec treeset , ordre par age croissant:");
		for(Personne p:pt) {
			System.out.println(p);
		}
		System.out.println("");
	Set<Personne> nomd=new TreeSet<>((a,b)->b.getnom().compareTo(a.getnom()));
	
	nomd.add(P1);
	nomd.add(P2);
	nomd.add(P3);
	nomd.add(P4);
	nomd.add(P5);
	
	System.out.println("Avec treeset , orde par nom decroissant :");
	System.out.println("");
	for(Personne p:nomd) {
		System.out.println(p);
	}
	}

}
