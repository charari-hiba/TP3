package ex6;

import java.util.*;

import ex4.Etudiant;
import ex5.Groupe;

public class TestMap {

	public static void main(String[] args) {
	
		        TreeMap<String, Groupe> groupes = new TreeMap<>();

		        Groupe g1 = new Groupe("Gr1");
		        Groupe g2 = new Groupe("Gr2");
		        Groupe g3 = new Groupe("Gr3");

		        Etudiant e1 = new Etudiant(1, "hanaa");
		        e1.addnote(14);
		        Etudiant e2 = new Etudiant(2, "Sara");
		        e2.addnote(15);
		        Etudiant e3 = new Etudiant(3, "Omar");
		        e3.addnote(10);
		        Etudiant e4 = new Etudiant(4, "Lina");
		        e4.addnote(16);
		        Etudiant e5 = new Etudiant(5, "hiba");
		        e5.addnote(11);

		        
		        g1.ajouteretudiant(e1);
		        g1.ajouteretudiant(e2);
		        g2.ajouteretudiant(e3);
		        g2.ajouteretudiant(e4);
		        g3.ajouteretudiant(e5);

		        groupes.put(g1.getNomGroupe(), g1);
		        groupes.put(g2.getNomGroupe(), g2);
		        groupes.put(g3.getNomGroupe(), g3);

		        System.out.println("LISTE DES GROUPES :");
		        for (Groupe g : groupes.values()) {
		            System.out.println(g);
		        }

		        System.out.println(" RECHERCHE DE L'ÉTUDIANT matricule 2 :");
		        rechercherEtudiantDansTousLesGroupes(groupes, 2);

		        System.out.println(" GROUPES TRIÉS PAR NOMBRE D'ÉTUDIANTS :");
		        trierGroupesParEffectif(groupes);
		    }

		   
		    public static void rechercherEtudiantDansTousLesGroupes(
		            Map<String, Groupe> groupes, int matricule) {

		        for (Groupe g : groupes.values()) {
		            Etudiant e = g.rechercher(matricule);
		            if (e != null) {
		                System.out.println(e + " trouvé dans le groupe " + g.getNomGroupe());
		                return;
		            }
		        }
		        System.out.println("Étudiant non trouvé");
		    }

		   
		    public static void trierGroupesParEffectif(
		            Map<String, Groupe> groupes) {

		        List<Groupe> liste = new ArrayList<>(groupes.values());

		        liste.sort(Comparator.comparingInt(Groupe::NombreEtudiants));

		        for (Groupe g : liste) {
		            System.out.println(g);
		        }
		    }
		}

