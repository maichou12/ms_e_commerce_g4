package isi.com.detailsTransaction.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "details_transaction")
public class DetailsTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID du transfert (provenant du MS transfer)
    @Column(name = "transfert_id", nullable = false)
    private Long transfertId;

    @Column(name = "compte_emetteur", nullable = false)
    private UUID compteEmetteur;

    @Column(name = "compte_recepteur", nullable = false)
    private UUID compteRecepteur;

    // getters/setters


    public Long getTransfertId() {
        return transfertId;
    }

    public void setTransfertId(Long transfertId) {
        this.transfertId = transfertId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public UUID getCompteEmetteur() {
        return compteEmetteur;
    }

    public void setCompteEmetteur(UUID compteEmetteur) {
        this.compteEmetteur = compteEmetteur;
    }

    public UUID getCompteRecepteur() {
        return compteRecepteur;
    }

    public void setCompteRecepteur(UUID compteRecepteur) {
        this.compteRecepteur = compteRecepteur;
    }
}
