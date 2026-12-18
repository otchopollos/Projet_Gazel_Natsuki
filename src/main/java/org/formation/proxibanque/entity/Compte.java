package org.formation.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.formation.proxibanque.exception.SoldeInsuffisantException;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Getter
@NoArgsConstructor
public abstract class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private BigDecimal solde = BigDecimal.ZERO;
    private LocalDate dateOuverture = LocalDate.now();

    public Compte(String numero) {
        this.numero = numero;
    }

    public void crediter(BigDecimal montant) {
        solde = solde.add(montant);
    }

    public void debiter(BigDecimal montant) {
        if (!peutDebiter(montant))
            throw new SoldeInsuffisantException(numero);
        solde = solde.subtract(montant);
    }

    protected abstract boolean peutDebiter(BigDecimal montant);
}