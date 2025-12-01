package isi.com.transfert_service.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transfert")
public class Transfert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // montant du transfert
    @Column(name = "montant", nullable = false)
    private Double montant;

    @Column(name = "date_transfert")
    private LocalDateTime dateTransfert;

    // type : PAYMENT / REFUND
    @Column(name = "type_transfert")
    private String type;

    public Transfert() {}

    public Transfert(Double montant, String type) {
        this.montant = montant;
        this.type = type;
        this.dateTransfert = LocalDateTime.now();
    }

    // getters/setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public LocalDateTime getDateTransfert() {
        return dateTransfert;
    }

    public void setDateTransfert(LocalDateTime dateTransfert) {
        this.dateTransfert = dateTransfert;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


}
