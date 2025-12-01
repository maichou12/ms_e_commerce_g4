package isi.com.compte_service.controller;

import isi.com.compte_service.entity.Compte;
import isi.com.compte_service.services.CompteService;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

/**
 * Controller GraphQL : expose les requêtes/mutations pour Compte
 */
@Controller
public class CompteGraphqlController {

//    private final CompteService service;
//
//    public CompteGraphqlController(CompteService service) {
//        this.service = service;
//    }
//
//    @QueryMapping
//    public Compte getCompte(@Argument String numCompte) {
//        return service.getByNumCompte(java.util.UUID.fromString(numCompte));
//    }
//
////    @MutationMapping
////    public Compte createCompte(@Argument String typeCompte, @Argument Double initialSolde) {
////        Compte c = new Compte();
////        c.setTypeCompte(typeCompte);
////        c.setSolde(initialSolde == null ? 0.0 : initialSolde);
////        return service.createCompte(c);
////    }
//
//    @MutationMapping
//    public Compte debiter(@Argument String numCompte, @Argument Double montant) {
//        return service.debiter(java.util.UUID.fromString(numCompte), montant);
//    }
//
//    @MutationMapping
//    public Compte crediter(@Argument String numCompte, @Argument Double montant) {
//        return service.crediter(java.util.UUID.fromString(numCompte), montant);
//    }

}
