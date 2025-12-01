package org.example;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class LingoLogica {
    private int rigaLavoro;
    private int punteggio = 0;
    private String nome, cognome;
    private String parolaDaIndovinare;
    private char[] lettereCorrette=new char[5];
    private ArrayList<String> paroleTot = new ArrayList<>();


    public LingoLogica(ArrayList<String> parole, String nom, String cog) {
        // Controlla se la lista delle parole ha meno di 3 elementi
        if (parole.size() < 3) {
            // Se sì, lancia un'eccezione personalizzata
            throw new ParoleDaGiocareNotValidException();
        } else {
            // Altrimenti, aggiungi tutte le parole alla lista paroleTot
            paroleTot.addAll(parole);
        }
        // Imposta il cognome
        setCognome(cog);
        // Imposta il nome
        setNome(nom);
        // Assegna il nome e cognome ai campi corrispondenti
        nome = nom;
        cognome = cog;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    // Metodo per impostare il nome
    public void setNome(String nome) {
        // Controlla se il nome è vuoto
        if (nome.isEmpty())
            // Se sì, lancia un'eccezione personalizzata
            throw new NomeGiocatoreInvalidoException();
        // Assegna il nome al campo corrispondente
        this.nome = nome;
    }

    // Metodo per impostare il cognome
    public void setCognome(String cognome) {
        // Controlla se il cognome è vuoto
        if (cognome.isEmpty())
            // Se sì, lancia un'eccezione personalizzata
            throw new CognomeGiocatoreInvalidoException();
        // Assegna il cognome al campo corrispondente
        this.cognome = cognome;
    }

    // Metodo per verificare la riga inserita
    public boolean VerificaRiga(JTextField[][] campiDiTesto, int k) {
        boolean giusto = false, oneLetter = true;
        // Controlla se l'indice k è valido
        if (k >= 0 && k < 5) {
            giusto = true;
            boolean[] lettereUsate = new boolean[5];
            for(int i=0;i<lettereUsate.length;i++){
                lettereUsate[i]=false;
            }
            // Ciclo per ogni colonna della riga
            for (int p = 0; p < 5; p++) {
                // Prende la lettera inserita nella cella
                String letteraInserita = campiDiTesto[k][p].getText().toLowerCase();
                // Prende la lettera corrispondente nella parola da indovinare
                char letteraDaIndovinare = parolaDaIndovinare.charAt(p);
                // Controlla se la cella contiene più di una lettera
                if (letteraInserita.length() > 1 && oneLetter) {
                    // Mostra un messaggio di errore se contiene più di una lettera
                    JOptionPane.showMessageDialog(null, "Devi inserire una lettera a cella!!!");
                    oneLetter = false;
                }
                // Controlla se la lettera inserita è corretta
                if (letteraInserita.equalsIgnoreCase(letteraDaIndovinare + "")) {
                    // Imposta lo sfondo della cella a verde
                    campiDiTesto[k][p].setBackground(Color.GREEN);
                    lettereUsate[p] = true;
                    lettereCorrette[p] = letteraDaIndovinare;
                } else {
                    giusto = false;
                }
            }

            // Secondo ciclo per verificare lettere esatte in posizioni sbagliate
            for (int p = 0; p < 5; p++) {
                // Prende la lettera inserita nella cella
                String letteraInserita = campiDiTesto[k][p].getText().toLowerCase();
                // Controlla se la cella non è già stata colorata di verde
                if (campiDiTesto[k][p].getBackground() != Color.GREEN) {
                    // Ciclo per controllare ogni lettera della parola da indovinare
                    for (int q = 0; q < 5; q++) {
                        // Controlla se la lettera non è già stata usata e se corrisponde a una lettera della parola
                        if (!lettereUsate[q] && letteraInserita.equalsIgnoreCase(parolaDaIndovinare.charAt(q) + "")) {
                            // Imposta lo sfondo della cella a giallo
                            campiDiTesto[k][p].setBackground(Color.YELLOW);
                            lettereUsate[q] = true;
                            break;
                        }
                    }
                }
            }
        }
        // Restituisce true se tutte le lettere sono corrette, altrimenti false
        return giusto;
    }

    public int getRigaLavoro() {
        return rigaLavoro;
    }

    public void setRigaLavoro(int rigaLavoro) {
        if (rigaLavoro >= 0 && rigaLavoro <= 5)
            this.rigaLavoro = rigaLavoro;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void setPunteggio(int punteggio) {
        if (punteggio >= 0)
            this.punteggio = punteggio;
    }

    public String getParolaDaIndovinare() {
        return parolaDaIndovinare;
    }

    public void setParolaDaIndovinare(String parolaDaIndovinare) {
        if (!parolaDaIndovinare.isEmpty())
            this.parolaDaIndovinare = parolaDaIndovinare;
    }

    public char getLettereCorrette(int i) {
        return lettereCorrette[i];
    }

    public void setLettereCorrette(int i,char valore) {
        this.lettereCorrette[i] = valore;
    }

    public String getParoleTot(int i) {
        return paroleTot.get(i);
    }

    public void RimuoviParoleTot(int i){
        paroleTot.remove(i);
    }

    public boolean isVuoto(){
        return paroleTot.isEmpty();
    }
}