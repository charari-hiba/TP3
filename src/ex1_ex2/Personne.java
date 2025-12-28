package ex1_ex2;

import java.util.Objects;

public class Personne implements Comparable<Personne>{

	private String nom;
	private int age;
	
	public String getnom() {
		return nom;
	}
	
	public int getage() {
		return age;
	}
	
	public Personne(String n,int a){
		this.nom=n;
		this.age=a;
	}
	
@Override
public boolean equals(Object obj) {
	if(this==obj) return true;
	if(!(obj instanceof Personne)) return false;
	Personne p=(Personne)obj;
	return Objects.equals(nom, p.nom) && this.age==p.age ;	
}

@Override
public int hashCode() {
	int result=17;
	result=31*result+age;
	result=31*result+ nom.hashCode();
	return result;
}


@Override 
public int compareTo(Personne p) {
	return this.age-p.age;
}

public String toString() {
	return "name :"+nom+" | age : "+age;
}


}


