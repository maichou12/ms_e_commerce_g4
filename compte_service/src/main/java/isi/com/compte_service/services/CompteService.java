package isi.com.compte_service.services;

import isi.com.compte_service.entity.Compte;
import isi.com.compte_service.repository.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Service qui expose les opérations sur les comptes :
 * - trouver compte par UUID
 * - debiter / crediter solde (atomicité garantie par Transactional)
 */

@Service
public class CompteService {

//    private final CompteRepository repo;
//
//    public CompteService(CompteRepository repo) {
//        this.repo = repo;
//    }

//    public Compte createCompte(Compte c) {
//        if (c.getNumCompte() == null) c.setNumCompte(UUID.randomUUID());
//        if (c.getSolde() == null) c.setSolde(0.0);
//        c.setDateCreation(java.time.LocalDate.now());
//        return repo.save(c);
//    }

//    public Compte getByNumCompte(UUID numCompte) {
//        return repo.findByNumCompte(numCompte)
//                .orElseThrow(() -> new RuntimeException("Compte non trouvé"));
//    }
//
//    /**
//     * Débite le compte (vérifie le solde).
//     */
//    @Transactional
//    public Compte debiter(UUID numCompte, double montant) {
//        Compte c = getByNumCompte(numCompte);
//        if (c.getSolde() < montant) {
//            throw new RuntimeException("Solde insuffisant");
//        }
//        c.setSolde(c.getSolde() - montant);
//        return repo.save(c);
//    }
//
//    /**
//     * Créditer le compte.
//     */
//    @Transactional
//    public Compte crediter(UUID numCompte, double montant) {
//        Compte c = getByNumCompte(numCompte);
//        c.setSolde(c.getSolde() + montant);
//        return repo.save(c);
//    }

}
