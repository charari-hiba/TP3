package ex4;

import java.util.ArrayList;


public class Etudiant {

	private int matricule;
	private String nom;
	private ArrayList<Double>notes;
	
	public int getmatricule() {
		return matricule;
	}
	
	public String getnom() {
		return nom;
	}
	
	public Etudiant(int m,String n) {
		this.matricule=m;
		this.nom=n;
		this.notes= new ArrayList<>();
	}
	
	public void addnote(double note) {
		notes.add(note);
	}
	
	public double calculemoyenne() {
		if(notes.isEmpty()) return 0;
		
		double somme=0;
		for(double note:notes) {
			somme+=note;
		}
		return somme/notes.size();
	}
	
	
	@Override
	public String toString() {
		return matricule+"-"+nom+"|moyenne :"+calculemoyenne();
	}
}
