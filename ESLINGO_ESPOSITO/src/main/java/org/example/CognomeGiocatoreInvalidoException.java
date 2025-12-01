package org.example;

public class CognomeGiocatoreInvalidoException extends RuntimeException
{
    public CognomeGiocatoreInvalidoException(){
        super("Il cognome del giocatore è invalido");
    }
}
