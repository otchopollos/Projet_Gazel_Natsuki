package org.formation.proxibanque.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class CompteCourant extends Compte {

    private BigDecimal decouvert = new BigDecimal("1000");

    public CompteCourant(String numero) {
        super(numero);
    }

    @Override
    protected boolean peutDebiter(BigDecimal montant) {
        return getSolde().subtract(montant).compareTo(decouvert.negate()) >= 0;
    }
}