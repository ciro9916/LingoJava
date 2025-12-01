package org.example;

public class NomeGiocatoreInvalidoException extends RuntimeException
{
    public NomeGiocatoreInvalidoException(){
        super("Il nome del giocatore non e' valido");
    }
}
