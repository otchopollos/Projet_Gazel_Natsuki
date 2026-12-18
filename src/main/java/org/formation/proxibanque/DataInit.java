package org.formation.proxibanque;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.entity.CompteCourant;
import org.formation.proxibanque.entity.CompteEpargne;
import org.formation.proxibanque.repository.ClientRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInit {

    private final ClientRepository clientRepository;

    @PostConstruct
    void initDb() {
        Client dupont = new Client();
        dupont.setNom("Dupont");
        dupont.setPrenom("Jean");
        dupont.setVille("Paris");
        CompteCourant c1 = new CompteCourant("C001");
        c1.crediter(new BigDecimal("2000"));
        CompteEpargne e1 = new CompteEpargne("E001");
        e1.crediter(new BigDecimal("5000"));
        dupont.setCompteCourant(c1);
        dupont.setCompteEpargne(e1);

        Client martin = new Client();
        martin.setNom("Martin");
        martin.setPrenom("Lea");
        martin.setVille("Lyon");
        CompteCourant c2 = new CompteCourant("C002");
        c2.crediter(new BigDecimal("300"));
        martin.setCompteCourant(c2);

        clientRepository.save(dupont);
        clientRepository.save(martin);
    }
}