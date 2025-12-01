package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.Random;

public class Word {
    private static final String FILE_NAME = "FiveLetter.txt";

    public static ArrayList<String> selezionaParoleCasuali(int n) {
        // Chiama il metodo FileWriter che scrive su FiveLetter.txt le parole da indovinare
        Word.FileConParoleDaIndovinare();
        // ArrayList che conterrà tutte le parole contenute in FiveLetter.txt
        ArrayList<String> parole = new ArrayList<>();
        // ArrayList che conterrà le parole selezionate
        ArrayList<String> paroleSelezionate = new ArrayList<>();
        Random random = new Random();

        // Utilizzo un try_with_resources per chiudere automaticamente lo stream al termine del blocco try
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                parole.add(line);
            }

            // Utilizzo un ciclo while per selezionare n parole casuali dall'ArrayList
            while (paroleSelezionate.size() < n && !parole.isEmpty()) {
                // Utilizzo un random per ottenere una parola casuale dall'ArrayList
                int index = random.nextInt(parole.size());
                String parola = parole.get(index);
                // Controlla se la parola è già stata precedentemente selezionata, per non duplicare
                if (!paroleSelezionate.contains(parola)) {
                    paroleSelezionate.add(parola);
                }
                // Rimuove la parola selezionata dall'ArrayList
                parole.remove(index);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return paroleSelezionate;
    }

    public static void FileConParoleDaIndovinare() {
        // Scrive una serie di parole da 5 lettere sul file FiveLetter.txt utilizzando un FileWriter
        try (FileWriter f = new FileWriter("FiveLetter.txt", false);
             PrintWriter fOut = new PrintWriter(f)) {
            fOut.println("video");
            fOut.println("lucio");
            fOut.println("brema");
            fOut.println("siena");
            fOut.println("paolo");
            fOut.println("cielo");
            fOut.println("piero");
            fOut.println("pasta");
            fOut.println("lucia");
            fOut.println("monza");
            fOut.println("visto");
            fOut.println("pollo");
            fOut.println("cuoio");
            fOut.println("frate");
            fOut.println("aglio");
            fOut.println("padre");
            fOut.println("madre");
            fOut.println("koala");
            fOut.println("busta");
            fOut.println("sette");
            fOut.println("corsa");
            fOut.println("disco");
            fOut.println("costa");
            fOut.println("ovale");
            fOut.println("soldi");
            fOut.println("fisso");
            fOut.println("anima");
            fOut.println("gatto");
            fOut.println("pizza");
            fOut.println("abaco");
            fOut.println("mania");
            fOut.println("pazzo");
            fOut.println("vetro");
            fOut.println("parto");
            fOut.println("drago");
            fOut.println("lecce");
            fOut.println("asino");
            fOut.println("praga");
            fOut.println("crudo");
            fOut.println("cotto");
            fOut.println("testa");
            fOut.println("rosso");
            fOut.println("rughe");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void Giocatori(String nome, String cognome, int punteggio)
    {
        // Utilizzo un try normale con chiusura manuale dello stream
        try {
            // Apertura stream di scrittura file
            FileWriter f = new FileWriter("Partecipanti.txt",true);
            PrintWriter fOut =new PrintWriter(f);
            // Scrittura di un giocatore sul file Partecipanti.txt
            fOut.println("Nome: "+nome+" Cognome: "+cognome+" punteggio: "+punteggio);
            fOut.flush();
            // Chiusura stream di scrittura file
            f.close();
        }catch(IOException e)
        {
            System.out.println(e.getMessage());
        }

        // Restituisce il contenuto di Partecipanti.txt utilizzando un BufferedReader
        System.out.println("Contenuto del file Partecipanti.txt dopo l'aggiunta di un giocatore:");
        // Utilizzo un try_with_resources per chiudere automaticamente lo stream al termine del blocco try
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