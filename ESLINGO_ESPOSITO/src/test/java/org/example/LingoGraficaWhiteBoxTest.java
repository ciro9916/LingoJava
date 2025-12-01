package org.example;
import org.junit.jupiter.api.*;

import java.util.ArrayList;

public class LingoGraficaWhiteBoxTest {

    // Dichiarazione delle variabili di istanza
    private LingoGrafica grafica;

    // Metodo di setup che viene eseguito prima di ogni test
    @BeforeEach
    void setUp() {
        // Inizializzazione della lista di parole
        ArrayList<String> parole = new ArrayList<>();
        parole.add("apple");
        parole.add("pearl");
        parole.add("grape");

        // Inizializzazione dei valori di nome e cognome
        String nome = "Mario";
        String cognome = "Rossi";

        // Creazione dell'istanza di LingoGrafica
        grafica = new LingoGrafica(parole, nome, cognome);
    }

    // Test per il metodo CreaPannello
    @Test
    void testCreaPannello() {
        // Creazione del pannello con la parola "apple"
        grafica.CreaPannello("apple");
        System.out.println("Dopo CreaPannello con 'apple':");
    }

    // Test per il metodo BloccaTutteRigheTranne
    @Test
    void testBloccaTutteRigheTranne() {
        // Creazione del pannello con la parola "apple"
        grafica.CreaPannello("apple");
        // Blocco di tutte le righe tranne la riga 0
        grafica.BloccaTutteRigheTranne(0);
        grafica.BloccaTutteRigheTranne(1);
        grafica.BloccaTutteRigheTranne(2);
        grafica.BloccaTutteRigheTranne(3);
        grafica.BloccaTutteRigheTranne(4);
        grafica.BloccaTutteRigheTranne(-1);
        grafica.BloccaTutteRigheTranne(5);
    }

    // Test per il metodo VerificaRiga
    @Test
    void testVerificaRiga() {
        // Creazione del pannello con la parola "apple"
        grafica.CreaPannello("apple");

        // Inizializza lettereCorrette con alcuni valori non vuoti
        grafica.logica.setLettereCorrette(0,' ');
        grafica.logica.setLettereCorrette(1,' ');
        grafica.logica.setLettereCorrette(2,' ');
        grafica.logica.setLettereCorrette(3,' ');
        grafica.logica.setLettereCorrette(4,' ');

        // Chiama il metodo BloccaTutteRigheTranne con k = 2 per esempio
        grafica.BloccaTutteRigheTranne(2);

        grafica.setCampiDiTesto(2,0,"a");
        grafica.setCampiDiTesto(2,1,"p");
        grafica.setCampiDiTesto(2,2,"p");
        grafica.setCampiDiTesto(2,3,"e");
        grafica.setCampiDiTesto(2,4,"l");

        // Aggiungi stampe per verificare il comportamento
        for (int j = 0; j < 5; j++) {
            // Stampa il testo del campo di testo
            System.out.println("Campo di testo [2][" + j + "]: " + grafica.getCampiDiTesto(2,j).getText());
            // Stampa se il campo di testo è modificabile
            System.out.println("Campo di testo [2][" + j + "] editable: " + grafica.getCampiDiTesto(2,j).isEditable());
        }
    }

    // Test per il metodo Finale
    @Test
    void testFinale() {
        // Creazione del pannello con la parola "apple"
        grafica.CreaPannello("apple");
        // Chiama il metodo Finale con esito positivo
        grafica.Finale(true);
        System.out.println("Dopo click sul pulsante Finale:");

        // Modifica il valore di rigaLavoro
        grafica.logica.setRigaLavoro(3);
        // Chiama il metodo Finale con esito positivo
        grafica.Finale(false);
        System.out.println("Dopo click sul pulsante Finale:");
    }
}