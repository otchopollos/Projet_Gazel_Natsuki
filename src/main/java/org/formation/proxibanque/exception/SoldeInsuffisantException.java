package org.formation.proxibanque.exception;

public class SoldeInsuffisantException extends RuntimeException {
    public SoldeInsuffisantException(String numero) {
        super("pas assez d'argent sur le compte " + numero);
    }
}