package org.formation.proxibanque.dto;

import java.math.BigDecimal;

public record VirementDto(String numeroSource, String numeroDestination, BigDecimal montant) {
}