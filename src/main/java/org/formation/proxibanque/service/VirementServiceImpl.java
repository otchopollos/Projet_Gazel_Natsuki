package org.formation.proxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.entity.Compte;
import org.formation.proxibanque.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class VirementServiceImpl implements VirementService {

    private final CompteRepository repository;

    @Override
    @Transactional
    public void virement(String numeroSource, String numeroDestination, BigDecimal montant) {
        Compte source = trouver(numeroSource);
        Compte destination = trouver(numeroDestination);
        source.debiter(montant);
        destination.crediter(montant);
    }

    private Compte trouver(String numero) {
        return repository.findByNumero(numero)
                .orElseThrow(() -> new IllegalArgumentException("compte " + numero + " introuvable"));
    }
}