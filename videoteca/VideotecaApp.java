package videoteca;

import java.util.ArrayList;
import java.util.Scanner;



public class VideotecaApp {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		ArrayList<clienti> clienti = VideotecaManager.caricaDati("clienti.dat");
		ArrayList<film> film = VideotecaManager.caricaDati("film.dat");
		ArrayList<noleggi> noleggi = VideotecaManager.caricaDati("noleggi.dat");
		int scelta;
		System.out.println("Benvenuto nel programma di gestione della Videoteca");
		do
		{
			System.out.println("Scegli una delle seguenti opzioni \n");
			System.out.println("1. Aggiungi un film");
			System.out.println("2. Stampa Lista Film");
			System.out.println("3. Aggiungi Cliente");
			System.out.println("4. Stampa Lista Clienti");
			System.out.println("5. Noleggia un film");
			System.out.println("6. Restituisci un film");
			System.out.println("7. Stampa Lista noleggi");
			System.out.println("8. Salva tutto");
			System.out.println("0. Esci dal programma");
			scelta = scan.nextInt();
			
			switch(scelta)
			{
			case 1: film f = new film();
			f.AggiungiFilm();
			film.add(f);
			break;
			case 2: if(film.isEmpty())
			{
				System.out.println("Nessun film presente!");
			}
			
			System.out.println("Lista Film: \n");
			for (film fi: film)
			{
				System.out.println(fi.StampaListaFilm());
				
			}
			break;
			case 3:
				clienti c = new clienti();
				c.AggiungiCliente();
				clienti.add(c);
				break;
			case 4:if(clienti.isEmpty())
			{
				System.out.println("Nessun cliente presente!");
			}
			
			System.out.println("Lista Clienti: \n");
			for (clienti cl: clienti)
			{
				System.out.println(cl.StampaListaClienti());
				
			}
			break;
			case 5:
				if (clienti.isEmpty() || film.isEmpty()) {
                    System.out.println("Devi avere almeno un cliente e un film per fare un noleggio!");
                    break;
                }
                System.out.println("Seleziona cliente:");
                for (int i = 0; i < clienti.size(); i++) {
                    System.out.println((i + 1) + ". " + clienti.get(i).StampaListaClienti());
                }
                int sceltaCliente = scan.nextInt() - 1;

                System.out.println("Seleziona film:");
                for (int i = 0; i < film.size(); i++) {
                    System.out.println((i + 1) + ". " + film.get(i).StampaListaFilm());
                }
                int sceltaFilm = scan.nextInt() - 1;

                noleggi n = new noleggi();
                n.noleggiaFilm(clienti.get(sceltaCliente), film.get(sceltaFilm));
                noleggi.add(n);
                break;
			case 6:
				if (noleggi.isEmpty()) {
                    System.out.println("Nessun noleggio presente!");
                    break;
                }
                System.out.println("Seleziona noleggio da restituire:");
                for (int i = 0; i < noleggi.size(); i++) {
                    System.out.println((i + 1) + ". " + noleggi.get(i).stampaListaNoleggi());
                }
                int sceltaNoleggio = scan.nextInt() - 1;
                noleggi.get(sceltaNoleggio).aggiungiRestituzione();
                break;
            case 7:
                if (noleggi.isEmpty()) {
                    System.out.println("Nessun noleggio presente!");
                } else {
                    System.out.println("Lista Noleggi:");
                    for (noleggi nol : noleggi) {
                        System.out.println(nol.stampaListaNoleggi());
                    }
                }
                break;
            case 8:
                VideotecaManager.salvaDati(clienti, "clienti.dat");
                VideotecaManager.salvaDati(film, "film.dat");
                VideotecaManager.salvaDati(noleggi, "noleggi.dat");
                break;
            case 0:
                System.out.println("Uscita dal programma in corso...");
                break;
            default:
                System.out.println("Scelta non valida!");
                break;
        }
			
		} while(scelta != 0);

	}
	

}
