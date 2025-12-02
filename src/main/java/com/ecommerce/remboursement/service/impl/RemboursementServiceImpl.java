package com.ecommerce.remboursement.service.impl;

import com.ecommerce.remboursement.entity.Remboursement;
import com.ecommerce.remboursement.entity.StatutRemboursement;
import com.ecommerce.remboursement.repository.RemboursementRepository;
import com.ecommerce.remboursement.service.RemboursementService;
import com.ecommerce.remboursement.service.dto.DemandeRemboursementDTO;
import com.ecommerce.remboursement.service.dto.TraitementRemboursementDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RemboursementServiceImpl implements RemboursementService {
    
    @Autowired
    private RemboursementRepository remboursementRepository;
    
    @Override
    @Transactional
    public Remboursement demanderRemboursement(DemandeRemboursementDTO demande) {
        System.out.println("Demande de remboursement pour transaction ID: " + demande.getTransactionId());
        
        // Simulation d'un compte client ID
        Long compteClientIdSimule = 123L;
        
        Remboursement remboursement = new Remboursement();
        remboursement.setTransactionId(demande.getTransactionId());
        remboursement.setMontantRembourse(demande.getMontant());
        remboursement.setMotif(demande.getMotif());
        remboursement.setCodeMarchand(demande.getCodeMarchand());
        remboursement.setCompteClientId(compteClientIdSimule);
        remboursement.setStatut(StatutRemboursement.EN_ATTENTE);
        remboursement.setDateDemande(LocalDateTime.now());
        
        return remboursementRepository.save(remboursement);
    }
    
    @Override
    @Transactional
    public Remboursement traiterRemboursement(TraitementRemboursementDTO traitement) {
        Remboursement remboursement = remboursementRepository.findById(traitement.getRemboursementId())
            .orElseThrow(() -> new RuntimeException("Remboursement non trouvé avec ID: " + traitement.getRemboursementId()));
        
        if (remboursement.getStatut() != StatutRemboursement.EN_ATTENTE) {
            throw new RuntimeException("Le remboursement a déjà été traité");
        }
        
        if ("ACCEPTE".equalsIgnoreCase(traitement.getDecision())) {
            System.out.println("Remboursement " + traitement.getRemboursementId() + " accepté, montant: " + remboursement.getMontantRembourse());
            remboursement.setStatut(StatutRemboursement.TRAITE);
        } else {
            System.out.println("Remboursement " + traitement.getRemboursementId() + " refusé");
            remboursement.setStatut(StatutRemboursement.REFUSE);
        }
        
        remboursement.setDateTraitement(LocalDateTime.now());
        remboursement.setCommentaireTraitement(traitement.getCommentaire());
        
        return remboursementRepository.save(remboursement);
    }
    
    @Override
    @Transactional
    public Remboursement annulerRemboursement(Long remboursementId) {
        Remboursement remboursement = remboursementRepository.findById(remboursementId)
            .orElseThrow(() -> new RuntimeException("Remboursement non trouvé avec ID: " + remboursementId));
        
        if (remboursement.getStatut() == StatutRemboursement.TRAITE) {
            throw new RuntimeException("Impossible d'annuler un remboursement déjà traité");
        }
        
        remboursement.setStatut(StatutRemboursement.ANNULE);
        System.out.println("Remboursement " + remboursementId + " annulé");
        
        return remboursementRepository.save(remboursement);
    }
    
    @Override
    public List<Remboursement> getRemboursementsByClient(Long compteClientId) {
        return remboursementRepository.findByCompteClientId(compteClientId);
    }
    
    @Override
    public List<Remboursement> getRemboursementsByMarchand(Integer codeMarchand) {
        // CORRIGÉ : "findByCodeMarchand" (avec "d")
        return remboursementRepository.findByCodeMarchand(codeMarchand);
    }
    
    @Override
    public List<Remboursement> getAllRemboursements(String statut) {
        if (statut != null && !statut.trim().isEmpty()) {
            try {
                StatutRemboursement statutEnum = StatutRemboursement.valueOf(statut.toUpperCase());
                return remboursementRepository.findByStatut(statutEnum);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Statut invalide: " + statut);
            }
        }
        return remboursementRepository.findAll();
    }
    
    @Override
    public Remboursement getRemboursementById(Long id) {
        return remboursementRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Remboursement non trouvé avec ID: " + id));
    }
}