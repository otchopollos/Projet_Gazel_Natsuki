package org.formation.proxibanque.domain.model;

import org.formation.proxibanque.domain.exception.SoldeInsuffisantException;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Compte {

    private final String numero;
    private BigDecimal solde;
    private final LocalDate dateOuverture;

    protected Compte(String numero, BigDecimal solde, LocalDate dateOuverture) {
        this.numero = numero;
        this.solde = solde;
        this.dateOuverture = dateOuverture;
    }

    public void crediter(BigDecimal montant) {
        checkMontant(montant);
        solde = solde.add(montant);
    }

    public void debiter(BigDecimal montant) {
        checkMontant(montant);
        if (!peutDebiter(montant))
            throw new SoldeInsuffisantException(numero, montant);
        solde = solde.subtract(montant);
    }

    protected abstract boolean peutDebiter(BigDecimal montant);

    private static void checkMontant(BigDecimal montant) {
        if (montant == null || montant.signum() <= 0)
            throw new IllegalArgumentException("le montant doit etre > 0, la t'as mis " + montant);
    }

    public String getNumero() { return numero; }
    public BigDecimal getSolde() { return solde; }
    public LocalDate getDateOuverture() { return dateOuverture; }
}