package org.example;
import org.junit.jupiter.api.*;

import java.util.ArrayList;

public class GiocatoreWhiteBoxTest {

    private Giocatore giocatore;

    @BeforeEach
    public void setUp() {
        // Crea un istanza Giocatore
        giocatore = new Giocatore();
    }

    @Test
    public void testStart() {
        // Stampa lo stato dopo la creazione dell'interfaccia
        System.out.println("Dopo Start:");
        System.out.println("Nome: " + giocatore.getNameLabel().getText());
        System.out.println("Cognome: " + giocatore.getSurnameLabel().getText());
        System.out.println("Frame visibile: " + giocatore.getFrame().isVisible());
        System.out.println("----");
    }

    @Test
    public void testButtonAction() {
        // Imposta i campi di testo
        giocatore.getNameField().setText("Mario");
        giocatore.getSurnameField().setText("Rossi");

        // Simula il click del bottone
        giocatore.getButton().doClick();


        try {
            giocatore.getNameField().setText("");
            giocatore.getSurnameField().setText("Arnold");

            // Simula il click del bottone
            giocatore.getButton().doClick();
        }catch (NomeGiocatoreInvalidoException e){
            System.out.println(e.getMessage());
        }


        try {
            giocatore.getNameField().setText("dsfg");
            giocatore.getSurnameField().setText("");

            // Simula il click del bottone
            giocatore.getButton().doClick();
        }catch (NomeGiocatoreInvalidoException e){
            System.out.println(e.getMessage());
        }

        System.out.println("Dopo click sul bottone:");
        // Poiché il frame viene chiuso dopo il click, stampiamo solo un messaggio
        System.out.println("Frame chiuso, gioco iniziato.");
    }
}