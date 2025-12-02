package com.ecommerce.remboursement.repository;

import com.ecommerce.remboursement.entity.Remboursement;
import com.ecommerce.remboursement.entity.StatutRemboursement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RemboursementRepository extends JpaRepository<Remboursement, Long> {
    List<Remboursement> findByCompteClientId(Long compteClientId);
    
    List<Remboursement> findByCodeMarchand(Integer codeMarchand);
    
    List<Remboursement> findByStatut(StatutRemboursement statut);
    List<Remboursement> findByTransactionId(Long transactionId);
}