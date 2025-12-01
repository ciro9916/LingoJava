package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class LingoGrafica {
    // Variabile boolean utilizzata per reimpostare la logica.rigaLavoro a 0
    private boolean a = false;
    private JTextField[][] campiDiTesto;
    private JFrame finestra;
    private JPanel pannello;
    private JButton pulsanteFinale;
    LingoLogica logica;

    public LingoGrafica(ArrayList<String> parole, String nom, String cog) {
        // Crea un istanza LingoLogica per utilizzarne i metodi
        logica = new LingoLogica(parole, nom, cog);
        // Istanzia la finestra
        finestra = new JFrame("Lingo | Giocatore: "+nom+" "+cog);
        // Imposta la dimensione della finestra
        finestra.setSize(400, 300);
        // Colore sfondo
        finestra.setBackground(Color.GRAY);
        // Modifica Icon
        finestra.setIconImage(new ImageIcon("Icon.png").getImage());
        // Chiude il programma quando si chiude la finestra
        finestra.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Chiama il metodo CreaPannello
        CreaPannello(logica.getParoleTot(0));
        // Rende visibile la finestra
        finestra.setVisible(true);
    }

    public void CreaPannello(String parola) {
        logica.setRigaLavoro(0);

        // Istanzia un array con spazi vuoti per le lettere corrette
        for (int i = 0; i < 5; i++) {
            logica.setLettereCorrette(i,' ');
        }

        // Inserisce la parola da indovinare, rimuovendola da paroleTot
        logica.RimuoviParoleTot(0);
        logica.setParolaDaIndovinare(parola);

        // Istanzia una matrice JTextField: rappresenta gli spazi dove inserire le lettere
        campiDiTesto = new JTextField[5][5];

        // Crea un pannello GridLayout con 6 righe e 5 colonne, applicando un Font personalizzato a ogni campo
        pannello = new JPanel();
        pannello.setLayout(new GridLayout(6, 5, 20, 10));
        Font defaultFont = new Font("Arial", Font.PLAIN, 16);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                campiDiTesto[i][j] = new JTextField();
                campiDiTesto[i][j].setFont(defaultFont);
                pannello.add(campiDiTesto[i][j]);
            }
        }

        // Blocca tutte le righe a parte quella utilizzata per scrivere la parola
        BloccaTutteRigheTranne(logica.getRigaLavoro());
        // Inserisce e blocca la prima lettera
        campiDiTesto[0][0].setText(logica.getParolaDaIndovinare().charAt(0) + "");
        campiDiTesto[0][0].setEditable(false);

        // Creazione pulsante
        pulsanteFinale = new JButton("OK");
        pulsanteFinale.addActionListener(new AscoltatoreBottoni());
        pannello.add(pulsanteFinale);

        // Rimuove tutti i precedenti componenti dal pannello
        finestra.getContentPane().removeAll();

        // Aggiunge il pannello alla finestra
        finestra.add(pannello);

        // Metodi utilizzati per aggiornare l'interfaccia grafica
        finestra.revalidate();
        finestra.repaint();
    }

    public void Finale(boolean azzeccato) {
        // Inizializza boolean e assegna true se paroleTot non è vuoto
        boolean continuo = (!logica.isVuoto());

        // Se azzeccato è true, assegna/aggiunge un punteggio in base ai tentativi utilizzati
        if (azzeccato) {
            if (logica.getRigaLavoro() == 0)
                logica.setPunteggio(logica.getPunteggio()+30);
            else if (logica.getRigaLavoro() == 1 || logica.getRigaLavoro() == 2) {
                logica.setPunteggio(logica.getPunteggio()+20);
            } else if (logica.getRigaLavoro() == 3 || logica.getRigaLavoro() == 4) {
                logica.setPunteggio(logica.getPunteggio()+10);
            }
        }

        // Se continuo è true rigenera la finestra, se è false termina il gioco stampando i risultati
        if (continuo) {
            if (logica.getRigaLavoro() < 5)
                a = true;
            finestra.remove(pannello);
            CreaPannello(logica.getParoleTot(0));
        } else {
            String messaggio = "Il giocatore " + logica.getNome() + " " + logica.getCognome() + " ha fatto " + logica.getPunteggio() + " pt";
            JOptionPane.showMessageDialog(finestra, messaggio);
            Word.Giocatori(logica.getNome(), logica.getCognome(), logica.getPunteggio());
            System.exit(0);
        }
    }

    public void BloccaTutteRigheTranne(int k) {
        // Blocca tutte le righe tranne quella utilizzata per scrivere la parola
        if (k >= 0 && k < 5) {
            for (int i = 0; i < 5; i++) {
                if (i != k) {
                    for (int j = 0; j < 5; j++) {
                        campiDiTesto[i][j].setEditable(false);
                    }
                } else {
                    for (int j = 0; j < 5; j++) {
                        campiDiTesto[i][j].setEditable(true);
                        // Blocca le lettere indovinate
                        if (logica.getLettereCorrette(j)!= ' ') {
                            campiDiTesto[i][j].setText(logica.getLettereCorrette(j)+ "");
                            campiDiTesto[i][j].setEditable(false);
                        }
                    }
                }
            }
        }
    }

    public JTextField getCampiDiTesto(int i,int j) {
        return campiDiTesto[i][j];
    }

    public void setCampiDiTesto(int i,int j,String contenuto) {
        campiDiTesto[i][j].setText(contenuto);
    }

    // Chiama logica.VerificaRiga
    public boolean VerificaRiga(int k) {
        return logica.VerificaRiga(campiDiTesto, k);
    }


    // Ascoltatore per il pulsante finale
    private class AscoltatoreBottoni implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Se la riga è corretta chiama Finale(true) e assegna/aggiunge un punteggio
            if (VerificaRiga(logica.getRigaLavoro())){
                Finale(true);
            }
            logica.setRigaLavoro(logica.getRigaLavoro()+1);

            // Se a è true reimposta logica.rigaLavoro a 0 e si resetta a false
            if (a) {
                logica.setRigaLavoro(0);
                a = false;
            }

            // Se i tentativi finiscono chiama Finale(false), altrimenti sblocca la riga da utilizzare
            if (logica.getRigaLavoro() < 5)
                BloccaTutteRigheTranne(logica.getRigaLavoro());
            else
                Finale(false);
        }
    }
}