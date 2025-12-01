package org.example;

public class ParoleDaGiocareNotValidException extends RuntimeException
{
    public ParoleDaGiocareNotValidException(){
        super("Le parole che l'utente deve giocare non sono valide");
    }
}
