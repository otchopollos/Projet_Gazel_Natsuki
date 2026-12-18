package org.formation.proxibanque.domain.exception;

import java.math.BigDecimal;

public class SoldeInsuffisantException extends RuntimeException {
    public SoldeInsuffisantException(String numeroCompte, BigDecimal montant) {
        super("pas assez sur le compte " + numeroCompte + " pour sortir " + montant + " €");
    }
}