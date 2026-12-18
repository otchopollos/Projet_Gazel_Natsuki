package org.formation.proxibanque.service;

import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.entity.Client;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    Client creer(ClientCreateDto dto);
    List<Client> tous();
    Optional<Client> unClient(Long id);
    Optional<Client> modifier(Long id, ClientCreateDto dto);
    boolean supprimer(Long id);
}
