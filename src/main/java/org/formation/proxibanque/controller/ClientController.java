package org.formation.proxibanque.controller;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService service;

    @PostMapping
    Client creer(@RequestBody ClientCreateDto dto) {
        return service.creer(dto);
    }

    @GetMapping
    List<Client> tous() {
        return service.tous();
    }

    @GetMapping("{id}")
    ResponseEntity<Client> unClient(@PathVariable Long id) {
        return service.unClient(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("{id}")
    ResponseEntity<Client> modifier(@PathVariable Long id, @RequestBody ClientCreateDto dto) {
        return service.modifier(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> supprimer(@PathVariable Long id) {
        return service.supprimer(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}