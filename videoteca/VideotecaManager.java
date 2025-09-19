package videoteca;


import java.io.*;
import java.util.ArrayList;


public class VideotecaManager {

	

    
	
    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> caricaDati(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (ArrayList<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore nel caricamento da " + filename + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

   
    public static <T> void salvaDati(ArrayList<T> lista, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(lista);
            System.out.println("Dati salvati correttamente su " + filename);
        } catch (IOException e) {
            System.out.println("Errore nel salvataggio su " + filename + ": " + e.getMessage());
        }
    }
}

