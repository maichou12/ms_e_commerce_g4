package isi.com.transfert_service.service;


import isi.com.transfert_service.entity.Transfert;
import isi.com.transfert_service.repository.TransfertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


/**
 * PaiementService :
 * - reçoit les demandes de paiement (receivePayment)
 * - effectue les appels vers Compte-Service pour débiter/crediter
 * - enregistre les Transfert + DetailsTransaction
 *
 * On utilise WebClient pour appeler Compte-Service (endpoints REST exposés par Compte-Service).
 */
@Service
public class TransfertService {
    @Autowired
    private TransfertRepository repository;

    /**
     * Recevoir un paiement
     * type = PAYMENT
     */
    public Transfert receivePayment(Double montant) {
        Transfert t = new Transfert(montant, "PAYMENT");
        return repository.save(t);
    }

    /**
     * Consulter un paiement ou remboursement
     */
    public Transfert consultPayment(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transfer not found: " + id));
    }

}
