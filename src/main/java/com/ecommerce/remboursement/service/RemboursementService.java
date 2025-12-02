package com.ecommerce.remboursement.service;

import com.ecommerce.remboursement.entity.Remboursement;
import com.ecommerce.remboursement.service.dto.DemandeRemboursementDTO;
import com.ecommerce.remboursement.service.dto.TraitementRemboursementDTO;
import java.util.List;

public interface RemboursementService {
    Remboursement demanderRemboursement(DemandeRemboursementDTO demande);
    Remboursement traiterRemboursement(TraitementRemboursementDTO traitement);
    Remboursement annulerRemboursement(Long remboursementId);
    List<Remboursement> getRemboursementsByClient(Long compteClientId);
    List<Remboursement> getRemboursementsByMarchand(Integer codeMarchant);
    List<Remboursement> getAllRemboursements(String statut);
    Remboursement getRemboursementById(Long id);
}