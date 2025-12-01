package org.example;
import org.junit.jupiter.api.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class LingoLogicaBlackBoxTest {

    // Dichiarazione della variabile di istanza per LingoLogica
    private LingoLogica logica;
    // Dichiarazione della matrice di campi di testo
    private JTextField[][] campiDiTesto;

    // Metodo di setup che viene eseguito prima di ogni test
    @BeforeEach
    public void setUp() {
        // Inizializzazione della lista di parole
        ArrayList<String> parole = new ArrayList<>();
        parole.add("pasta");
        parole.add("pizza");
        parole.add("pollo");

        // Creazione dell'istanza di LingoLogica
        logica = new LingoLogica(parole, "Mario", "Rossi");
        // Imposta la parola da indovinare
        logica.setParolaDaIndovinare("pasta");
        // Inizializza l'array lettereCorrette con spazi vuoti
        for (int i=0;i<5;i++){
            logica.setLettereCorrette(i,' ');
        }

        // Inizializza un array di JTextField
        campiDiTesto = new JTextField[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                campiDiTesto[i][j] = new JTextField();
            }
        }
    }

    // Test per verificare una riga corretta
    @Test
    public void testVerificaRiga() {
        // Prepara l'input
        String[] attempt = {"p", "a", "s", "t", "a"};
        for (int i = 0; i < attempt.length; i++) {
            campiDiTesto[0][i].setText(attempt[i]);
        }

        // Chiama il metodo VerificaRiga
        boolean result = logica.VerificaRiga(campiDiTesto, 0);

        // Verifica l'output
        assertTrue(result);
        for (int i = 0; i < 5; i++) {
            assertEquals(Color.GREEN, campiDiTesto[0][i].getBackground());
        }
    }

    // Test per verificare una riga errata
    @Test
    public void testVerificaRigaErrata() {
        // Prepara l'input
        String[] attempt = {"r", "u", "b", "i", "o"};
        for (int i = 0; i < attempt.length; i++) {
            campiDiTesto[0][i].setText(attempt[i]);
        }

        // Chiama il metodo VerificaRiga
        boolean result = logica.VerificaRiga(campiDiTesto, 0);

        // Verifica l'output
        assertFalse(result);
        for (int i = 0; i < 5; i++) {
            assertNotEquals(Color.GREEN, campiDiTesto[0][i].getBackground());
        }
    }

    // Test per verificare una riga con lettere in posizione errata
    @Test
    public void testVerificaRigaPosErrata() {
        // Prepara l'input
        String[] attempt = {"p", "s", "a", "t", "a"};
        for (int i = 0; i < attempt.length; i++) {
            campiDiTesto[0][i].setText(attempt[i]);
        }

        // Chiama il metodo VerificaRiga
        boolean result = logica.VerificaRiga(campiDiTesto, 0);

        // Verifica l'output
        assertFalse(result);

        assertEquals(Color.YELLOW, campiDiTesto[0][1].getBackground());
        assertEquals(Color.YELLOW, campiDiTesto[0][2].getBackground());
        assertNotEquals(Color.YELLOW, campiDiTesto[0][3].getBackground());
    }
}