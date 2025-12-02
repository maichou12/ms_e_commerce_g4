package com.ecommerce.remboursement.service.dto;

public class DemandeRemboursementDTO {
    private Long transactionId;
    private Double montant;
    private String motif;
    private Integer codeMarchand;

    // Constructeur par défaut
    public DemandeRemboursementDTO() {}

    // Getters et Setters
    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Integer getCodeMarchand() {
        return codeMarchand;
    }

    public void setCodeMarchand(Integer codeMarchand) {
        this.codeMarchand = codeMarchand;
    }
}