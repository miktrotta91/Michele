package videoteca;

import java.io.Serializable;
import java.util.Scanner;

public class film implements Serializable {
	

private static final long serialVersionUID = 1L;


protected String titolo;
protected String genere;
protected String regista;
protected int numeroCopie;

public film() {}

public film(String titolo, String genere, String regista, int numeroCopie)
{
	this.titolo = titolo;
	this.genere = genere;
	this.regista = regista;
	this.numeroCopie = numeroCopie;
}

public String getTitolo() {
	return titolo;
}

public void setTitolo(String titolo) {
	this.titolo = titolo;
}

public String getGenere() {
	return genere;
}

public void setGenere(String genere) {
	this.genere = genere;
}

public String getRegista() {
	return regista;
}

public void setRegista(String regista) {
	this.regista = regista;
}

public static long getSerialversionuid() {
	return serialVersionUID;
}

public int getNumeroCopie() {
	return numeroCopie;
}

public void setNumeroCopie(int numeroCopie) {
	this.numeroCopie = numeroCopie;
}

public void AggiungiFilm() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Inserisci Titolo");
	titolo = sc.nextLine();
	System.out.println("Inserisci Genere");
	genere = sc.nextLine();
	System.out.println("Inserisci Regista");
	regista = sc.nextLine();
	System.out.println("Inserisci Numero Copie");
	numeroCopie = sc.nextInt();
	
	
	
}

public boolean decrementaCopia() {
    if (numeroCopie > 0) {
        numeroCopie--;
        return true;
    }
    return false;
}

public void incrementaCopia() {
    numeroCopie++;
}

public String StampaListaFilm() {
	return this.titolo + " " + this.genere + " " + this.regista + " Numero Copie: " + this.numeroCopie;
	
}
}
	



