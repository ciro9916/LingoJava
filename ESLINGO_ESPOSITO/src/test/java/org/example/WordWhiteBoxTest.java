package org.example;
import org.junit.jupiter.api.*;

import java.io.*;
import java.util.ArrayList;

public class WordWhiteBoxTest {

    @BeforeEach
    public void setUp() {
        // Chiama il metodo FileWriter che scrive su FiveLetter.txt le parole da indovinare
        Word.FileConParoleDaIndovinare();
    }

    @Test
    public void testSelezionaParoleCasuali() {
        // Chiama il metodo selezionaParoleCasuali che restituisce 3 parole casuali
        ArrayList<String> paroleCasuali = Word.selezionaParoleCasuali(3);
        // Stampa l'ArrayList contenente le 3 parole casuali
        System.out.println("Parole casuali selezionate:");
        for (String parola : paroleCasuali) {
            System.out.println(parola);
        }
    }

    @Test
    public void testFileConParoleDaIndovinare() {
        // Chiama il metodo FileWriter che scrive su FiveLetter.txt le parole da indovinare
        Word.FileConParoleDaIndovinare();
        // Restituisce il contenuto di FiveLetter.txt utilizzando un BufferedReader
        System.out.println("Contenuto del file FiveLetter.txt:");
        try (BufferedReader reader = new BufferedReader(new FileReader("FiveLetter.txt"))) {
            String line;
            // Stampa fino a quando "line" è null
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Test
    public void testGiocatori() {
        // Aggiunge un giocatore
        Word.Giocatori("Mario", "Rossi", 100);
        // Restituisce il contenuto di Partecipanti.txt utilizzando un BufferedReader
        System.out.println("Contenuto del file Partecipanti.txt dopo l'aggiunta di un giocatore:");
        try (BufferedReader reader = new BufferedReader(new FileReader("Partecipanti.txt"))) {
            String line;
            // Stampa fino a quando "line" è null
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}