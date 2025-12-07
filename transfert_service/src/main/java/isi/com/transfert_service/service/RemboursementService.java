package isi.com.transfert_service.service;

import isi.com.transfert_service.entity.Remboursement;
import isi.com.transfert_service.service.dto.DemandeRemboursementDTO;
import isi.com.transfert_service.service.dto.TraitementRemboursementDTO;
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