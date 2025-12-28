package ex3;

import java.util.Objects;

public class Contact {

	private String nom;
	private String telephone;
	
	public String getnom() {
		return nom;
	}
	
	public String gettelephone() {
		return telephone;
	}
	
	public Contact(String n,String t) {
		this.nom=n;
		this.telephone=t;
	}
	
	@Override
	public boolean equals(Object o) {
		if(this==o) return true;
		if(!(o instanceof Contact)) return false;
		Contact c=(Contact)o;
		return Objects.equals(nom,c.nom);
	}


@Override
public int hashCode() {
	return Objects.hash(nom);
}

public String toString() {
	return "Contact : "+nom+", "+telephone;
}

}
