package org.formation.proxibanque.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String codePostal;
    private String ville;
    private String telephone;

    @OneToOne(cascade = CascadeType.ALL)
    private CompteCourant compteCourant;

    @OneToOne(cascade = CascadeType.ALL)
    private CompteEpargne compteEpargne;

    public boolean estFortune() {
        BigDecimal total = BigDecimal.ZERO;
        if (compteCourant != null) total = total.add(compteCourant.getSolde());
        if (compteEpargne != null) total = total.add(compteEpargne.getSolde());
        return total.compareTo(new BigDecimal("500000")) > 0;
    }
}