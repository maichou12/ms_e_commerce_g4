package com.ecommerce.remboursement.controller;

import com.ecommerce.remboursement.entity.Remboursement;
import com.ecommerce.remboursement.service.RemboursementService;
import com.ecommerce.remboursement.service.dto.DemandeRemboursementDTO;
import com.ecommerce.remboursement.service.dto.TraitementRemboursementDTO;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class RemboursementGraphQLController {
    
    private final RemboursementService remboursementService;
    
    // Constructeur manuel
    public RemboursementGraphQLController(RemboursementService remboursementService) {
        this.remboursementService = remboursementService;
    }
    
    @MutationMapping
    public Remboursement demanderRemboursement(
        @Argument Long transactionId,
        @Argument Double montant,
        @Argument String motif,
        @Argument Integer codeMarchand) {
        
        DemandeRemboursementDTO demande = new DemandeRemboursementDTO();
        demande.setTransactionId(transactionId);
        demande.setMontant(montant);
        demande.setMotif(motif);
        demande.setCodeMarchand(codeMarchand);
        
        return remboursementService.demanderRemboursement(demande);
    }
    
    @MutationMapping
    public Remboursement traiterRemboursement(
        @Argument Long remboursementId,
        @Argument String decision,
        @Argument String commentaire) {
        
        TraitementRemboursementDTO traitement = new TraitementRemboursementDTO();
        traitement.setRemboursementId(remboursementId);
        traitement.setDecision(decision);
        traitement.setCommentaire(commentaire);
        
        return remboursementService.traiterRemboursement(traitement);
    }
    
    @MutationMapping
    public Remboursement annulerRemboursement(@Argument Long remboursementId) {
        return remboursementService.annulerRemboursement(remboursementId);
    }
    
    @QueryMapping
    public Remboursement remboursementById(@Argument Long id) {
        return remboursementService.getRemboursementById(id);
    }
    
    @QueryMapping
    public List<Remboursement> mesRemboursements(@Argument Long compteClientId) {
        return remboursementService.getRemboursementsByClient(compteClientId);
    }
    
    @QueryMapping
    public List<Remboursement> remboursementsParMarchant(@Argument Integer codeMarchand) {
        return remboursementService.getRemboursementsByMarchand(codeMarchand);
    }
    
    @QueryMapping
public List<Remboursement> tousRemboursements(@Argument String statut) {
    return remboursementService.getAllRemboursements(statut);
}
}