package org.formation.proxibanque.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CompteEpargne extends Compte {

    public static final BigDecimal TAUX_DEFAUT = new BigDecimal("0.03");

    private BigDecimal taux;

    public CompteEpargne(String numero) {
        super(numero, BigDecimal.ZERO, LocalDate.now());
        this.taux = TAUX_DEFAUT;
    }

    @Override
    protected boolean peutDebiter(BigDecimal montant) {
        return getSolde().compareTo(montant) >= 0;
    }

    public BigDecimal getTaux() { return taux; }
    public void setTaux(BigDecimal taux) { this.taux = taux; }
}