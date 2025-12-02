package com.ecommerce.remboursement.service.dto;

public class TraitementRemboursementDTO {
    private Long remboursementId;
    private String decision;
    private String commentaire;

    // Constructeur par défaut
    public TraitementRemboursementDTO() {}

    // Getters et Setters
    public Long getRemboursementId() {
        return remboursementId;
    }

    public void setRemboursementId(Long remboursementId) {
        this.remboursementId = remboursementId;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}