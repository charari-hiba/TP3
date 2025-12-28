package ex5;

import java.util.HashMap;
import java.util.Map;

import ex4.Etudiant;

public class Groupe {

	private String nom;
	private Map<Integer,Etudiant> g;
	
	public String getNomGroupe() {
		return nom;
	}
	
	public Groupe(String n) {
		this.nom=n;
		this.g=new HashMap<>();
	}
	
	public void ajouteretudiant(Etudiant e) {
		g.put(e.getmatricule(), e);
	}
	
	
	
	public Etudiant supprimer(int matricule) {
		return g.remove(matricule);
	}
	
	//methode utilisable dans ex6 
	
	public Etudiant rechercher(int matricule) {
		return g.get(matricule);
	}
	
	public int NombreEtudiants() {
        return g.size();
    }

   
    public double calculerMoyenneGroupe() {
        if (g.isEmpty()) return 0;

        double somme = 0;
        for (Etudiant e : g.values()) {
            somme += e.calculemoyenne();
        }
        return somme / g.size();
    }	
	
    @Override
    public String toString() {
        return nom +
                " - Effectif : " + NombreEtudiants() +
                " - Moyenne groupe : " + calculerMoyenneGroupe();
    }
}
