package org.formation.proxibanque.dto;

public record ClientCreateDto(
        String nom,
        String prenom,
        String adresse,
        String codePostal,
        String ville,
        String telephone,
        String numeroCompteCourant,
        String numeroCompteEpargne) {
}