package videoteca;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class noleggi implements Serializable {

private static final long serialVersionUID = 1L;
private clienti cliente;
private film film;
protected LocalDate dataNoleggio;
protected LocalDate dataScadenza;
protected LocalDate dataRestituzione;
protected static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

public noleggi() {}


public void noleggiaFilm(clienti cliente, film film) {
    if (film.decrementaCopia()) {
        this.cliente = cliente;
        this.film = film;
        this.dataNoleggio = LocalDate.now();
        this.dataScadenza = dataNoleggio.plusDays(14); 
        this.dataRestituzione = null;
        System.out.println("Film \"" + film.getTitolo() + "\" noleggiato da " +
                           cliente.getNome() + " " + cliente.getCognome());
    } else {
        System.out.println("❌ Nessuna copia disponibile per il film \"" + film.getTitolo() + "\"");
    }
}

public void aggiungiRestituzione() {
    if (dataRestituzione == null) {
        this.dataRestituzione = LocalDate.now();
        film.incrementaCopia();
        System.out.println("Film \"" + film.getTitolo() + "\" restituito da " +
                           cliente.getNome() + " " + cliente.getCognome());
    } else {
        System.out.println("Film già restituito!");
    }
}

public String stampaListaNoleggi() {
    String restituzione = (dataRestituzione == null) ? "Non restituito" : dtf.format(dataRestituzione);
    return "Cliente: " + cliente.getNome() + " " + cliente.getCognome() +
           " | Film: " + film.getTitolo() +
           " | Data Noleggio: " + dtf.format(dataNoleggio) +
           " | Scadenza: " + dtf.format(dataScadenza) +
           " | Restituzione: " + restituzione;
}


}
