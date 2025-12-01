package isi.com.transfert_service.controller;

import isi.com.transfert_service.entity.Transfert;
import isi.com.transfert_service.service.TransfertService;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;
import java.util.List;
import java.util.UUID;

/**
 * Expose les mutations/queries GraphQL du microservice Paiement
 */
@Controller
public class TransfertGraphqlController {
    private final TransfertService service;

    public TransfertGraphqlController(TransfertService service) {
        this.service = service;
    }

    /**
     * MUTATION : recevoir un paiement
     */
    @MutationMapping
    public Transfert receivePayment(@Argument Double montant) {
        return service.receivePayment(montant);
    }

    /**
     * QUERY : consulter un paiement ou remboursement
     */
    @QueryMapping
    public Transfert consultPayment(@Argument Long id) {
        return service.consultPayment(id);
    }
}
