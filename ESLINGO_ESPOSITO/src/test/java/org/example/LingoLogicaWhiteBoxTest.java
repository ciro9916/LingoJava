package org.example;
import org.junit.jupiter.api.*;

import javax.swing.*;
import java.util.ArrayList;

public class LingoLogicaWhiteBoxTest {

    // Dichiarazione della variabile di istanza per LingoLogica
    private LingoLogica logica;

    // Metodo di setup che viene eseguito prima di ogni test
    @BeforeEach
    public void setUp() {
        // Inizializzazione della lista di parole
        ArrayList<String> parole = new ArrayList<>();
        parole.add("apple");
        parole.add("pearl");
        parole.add("grape");

        // Inizializzazione dei valori di nome e cognome
        String nome = "Mario";
        String cognome = "Rossi";

        // Creazione dell'istanza di LingoLogica
        logica = new LingoLogica(parole, nome, cognome);
    }

    // Test per il metodo VerificaRiga
    @Test
    public void testVerificaRiga() {
        // Imposta la parola da indovinare
        logica.setParolaDaIndovinare("apple");
        // Inizializza l'array lettereCorrette con spazi vuoti
        for (int i = 0; i < 5; i++) {
            logica.setLettereCorrette(i,' ');
        }
        // Inizializza un array di JTextField
        JTextField[][] campiDiTesto = new JTextField[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                campiDiTesto[i][j] = new JTextField();
            }
        }
        // Imposta le lettere nei campi di testo
        campiDiTesto[0][0].setText("a");
        campiDiTesto[0][1].setText("p");
        campiDiTesto[0][2].setText("k");
        campiDiTesto[0][3].setText("zz");
        campiDiTesto[0][4].setText("l");

        // Verifica la riga 0
        boolean verifica = logica.VerificaRiga(campiDiTesto, 0);
        System.out.println("Dopo VerificaRiga con k=0:");
        // Stampa il risultato della verifica
        System.out.println("VerificaRiga: " + verifica);
    }
}