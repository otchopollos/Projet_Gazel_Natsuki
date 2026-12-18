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
public class CompteEpargne extends Compte {

    private BigDecimal taux = new BigDecimal("0.03");

    public CompteEpargne(String numero) {
        super(numero);
    }

    @Override
    protected boolean peutDebiter(BigDecimal montant) {
        return getSolde().compareTo(montant) >= 0;
    }
}