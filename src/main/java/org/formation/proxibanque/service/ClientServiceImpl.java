package org.formation.proxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.entity.CompteCourant;
import org.formation.proxibanque.entity.CompteEpargne;
import org.formation.proxibanque.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;

    @Override
    @Transactional
    public Client creer(ClientCreateDto dto) {
        Client client = new Client();
        remplir(client, dto);
        if (dto.numeroCompteCourant() != null)
            client.setCompteCourant(new CompteCourant(dto.numeroCompteCourant()));
        if (dto.numeroCompteEpargne() != null)
            client.setCompteEpargne(new CompteEpargne(dto.numeroCompteEpargne()));
        return repository.save(client);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> tous() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Client> unClient(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Optional<Client> modifier(Long id, ClientCreateDto dto) {
        return repository.findById(id).map(client -> {
            remplir(client, dto);
            return client;
        });
    }

    @Override
    @Transactional
    public boolean supprimer(Long id) {
        if (!repository.existsById(id))
            return false;
        repository.deleteById(id);
        return true;
    }

    private void remplir(Client client, ClientCreateDto dto) {
        client.setNom(dto.nom());
        client.setPrenom(dto.prenom());
        client.setAdresse(dto.adresse());
        client.setCodePostal(dto.codePostal());
        client.setVille(dto.ville());
        client.setTelephone(dto.telephone());
    }
}