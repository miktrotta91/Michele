package videoteca;

import java.io.Serializable;
import java.util.Scanner;

public class clienti implements Serializable {
	

private static final long serialVersionUID = 1L;
protected String nome;
protected String cognome;
protected String mail;


public clienti() {}

public clienti(String nome, String cognome, String mail)
{
	this.nome = nome;
	this.cognome = cognome;
	this.mail = mail;
}



public String getNome() {
	return nome;
}

public void setNome(String nome) {
	this.nome = nome;
}

public String getCognome() {
	return cognome;
}

public void setCognome(String cognome) {
	this.cognome = cognome;
}

public String getMail() {
	return mail;
}

public void setMail(String mail) {
	this.mail = mail;
}

public static long getSerialversionuid() {
	return serialVersionUID;
}

public void AggiungiCliente() {
	Scanner scann = new Scanner(System.in);
	System.out.println("Inserisci Nome");
	nome = scann.nextLine();
	System.out.println("Inserisci Cognome");
	cognome = scann.nextLine();
	System.out.println("Inserisci Mail");
	mail = scann.nextLine();
	
}

public String StampaListaClienti() {
	
	return this.nome + " " + this.cognome + " " + this.mail;
}


}
