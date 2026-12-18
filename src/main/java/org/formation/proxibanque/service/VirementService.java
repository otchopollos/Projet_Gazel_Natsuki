package org.formation.proxibanque.service;

import java.math.BigDecimal;

public interface VirementService {
    void virement(String numeroSource, String numeroDestination, BigDecimal montant);
}