package org.formation.proxibanque.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CompteCourant extends Compte {

    public static final BigDecimal DECOUVERT_DEFAUT = new BigDecimal("1000");

    private BigDecimal decouvertAutorise;

    public CompteCourant(String numero) {
        super(numero, BigDecimal.ZERO, LocalDate.now());
        this.decouvertAutorise = DECOUVERT_DEFAUT;
    }

    @Override
    protected boolean peutDebiter(BigDecimal montant) {
        return getSolde().subtract(montant).compareTo(decouvertAutorise.negate()) >= 0;
    }

    public BigDecimal getDecouvertAutorise() { return decouvertAutorise; }
    public void setDecouvertAutorise(BigDecimal decouvertAutorise) { this.decouvertAutorise = decouvertAutorise; }
}