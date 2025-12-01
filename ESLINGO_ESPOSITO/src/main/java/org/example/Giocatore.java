package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Giocatore {
    private JFrame frame;
    private JTextField nameField;
    private JTextField surnameField;
    private JButton button;
    private JLabel nameLabel, surnameLabel;

    public Giocatore() {
        Start();
    }

    public JFrame getFrame() {
        return frame;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getSurnameField() {
        return surnameField;
    }

    public JButton getButton() {
        return button;
    }

    public JLabel getNameLabel() {
        return nameLabel;
    }

    public JLabel getSurnameLabel() {
        return surnameLabel;
    }


    private void Start() {
        // Crea la finestra principale
        frame = new JFrame("Lingo: The Game v1.0");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 2, 10, 10));

        // Crea i componenti
        nameLabel = new JLabel("Nome: ");
        nameField = new JTextField();
        surnameLabel = new JLabel("Cognome: ");
        surnameField = new JTextField();
        button = new JButton("Inizio gioco");

        // Imposta il font dei componenti
        Font defaultFont = new Font("Times New Roman", Font.PLAIN, 18);
        nameLabel.setFont(defaultFont);
        surnameLabel.setFont(defaultFont);

        // Modifica Icon
        frame.setIconImage(new ImageIcon("Icon.png").getImage());

        // Aggiungi i componenti alla finestra
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(surnameLabel);
        frame.add(surnameField);

        // Etichetta per allineamento del bottone
        frame.add(new JLabel());

        // Creazione Bottone
        frame.add(button);
        button.addActionListener(new AscoltatoreBottoni());
        frame.setVisible(true);
    }

    // Classe privata per gestire gli eventi del bottone
    private class AscoltatoreBottoni implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Chiude la finestra, distruggendo le risorse dei suoi componenti
            frame.dispose();
            try {
                // Prende il nome e il cognome dalle nameField
                String nome = nameField.getText(), cognome = surnameField.getText();
                // Seleziona 3 parole casuali
                ArrayList<String> paroleCasuali = Word.selezionaParoleCasuali(3);
                System.out.println(paroleCasuali.toString());
                // Inizia il gioco
                LingoGrafica lingoGrafica = new LingoGrafica(paroleCasuali, nome, cognome);

            }catch (NomeGiocatoreInvalidoException | CognomeGiocatoreInvalidoException | ParoleDaGiocareNotValidException o){
                System.out.println(o.getMessage());
            }
        }
    }
}