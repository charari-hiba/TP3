package ex3;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Annuaire {

private Map<String,Contact> contacts=new HashMap<String,Contact>();
	
public void ajoutercontact(Contact c) {
	contacts.put(c.getnom(), c);
}

public Contact rechercher(String nom) {
		return contacts.get(nom);
}

public void supprimer(String nom) {
	 contacts.remove(nom);
}

public void afficherordalph() {
	TreeMap<String,Contact> t=new TreeMap<>(contacts);
	for(Contact c:t.values()) {
		System.out.println(c);
	}
}
public static void main(String[] args) {
	Annuaire a=new Annuaire();
	
	Contact c1=new Contact("hiba","0612345678");
	Contact c2=new Contact("mia","0612374678");
	Contact c3=new Contact("reda","0622345678");
	Contact c4=new Contact("asmaa","0612345632");
	Contact c5=new Contact("skar","0764234567");
	
	a.ajoutercontact(c1);
	a.ajoutercontact(c2);
	a.ajoutercontact(c3);
	a.ajoutercontact(c4);
	a.ajoutercontact(c5);
	
	
	System.out.println("liste de contacts trieés en ordre alphabetique  :");
	a.afficherordalph();
	
	System.out.println("recherche skar :"+a.rechercher("skar"));
	
	a.supprimer("skar");
	System.out.println("liste apres suppression de skar :");
	a.afficherordalph();
	
	
	
	
}
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   

}
