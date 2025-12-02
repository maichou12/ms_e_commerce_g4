package com.ecommerce.remboursement.entity;

// IMPORTANT : Spring Boot 3 utilise jakarta.persistence
// Si tu restes en Spring Boot 2.7, change en javax.persistence
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "remboursements")
public class Remboursement {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "transaction_id", nullable = false)
    private Long transactionId;
    
    @Column(name = "montant_rembourse", nullable = false)
    private Double montantRembourse;
    
    @Column(nullable = false, length = 500)
    private String motif;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutRemboursement statut = StatutRemboursement.EN_ATTENTE;
    
    @Column(name = "compte_client_id", nullable = false)
    private Long compteClientId;
    
    @Column(name = "code_marchand", nullable = false)
    private Integer codeMarchand;
    
    @Column(name = "date_demande", nullable = false)
    private LocalDateTime dateDemande = LocalDateTime.now();
    
    @Column(name = "date_traitement")
    private LocalDateTime dateTraitement;
    
    @Column(name = "commentaire_traitement", length = 1000)
    private String commentaireTraitement;
    
    // Constructeurs
    public Remboursement() {}
    
    public Remboursement(Long id, Long transactionId, Double montantRembourse, String motif, 
                         StatutRemboursement statut, Long compteClientId, Integer codeMarchand,
                         LocalDateTime dateDemande, LocalDateTime dateTraitement, String commentaireTraitement) {
        this.id = id;
        this.transactionId = transactionId;
        this.montantRembourse = montantRembourse;
        this.motif = motif;
        this.statut = statut;
        this.compteClientId = compteClientId;
        this.codeMarchand = codeMarchand;
        this.dateDemande = dateDemande;
        this.dateTraitement = dateTraitement;
        this.commentaireTraitement = commentaireTraitement;
    }
    
    // Getters et Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getTransactionId() {
        return transactionId;
    }
    
    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }
    
    public Double getMontantRembourse() {
        return montantRembourse;
    }
    
    public void setMontantRembourse(Double montantRembourse) {
        this.montantRembourse = montantRembourse;
    }
    
    public String getMotif() {
        return motif;
    }
    
    public void setMotif(String motif) {
        this.motif = motif;
    }
    
    public StatutRemboursement getStatut() {
        return statut;
    }
    
    public void setStatut(StatutRemboursement statut) {
        this.statut = statut;
    }
    
    public Long getCompteClientId() {
        return compteClientId;
    }
    
    public void setCompteClientId(Long compteClientId) {
        this.compteClientId = compteClientId;
    }
    
    public Integer getCodeMarchand() {
        return codeMarchand;
    }
    
    public void setCodeMarchand(Integer codeMarchand) {
        this.codeMarchand = codeMarchand;
    }
    
    public LocalDateTime getDateDemande() {
        return dateDemande;
    }
    
    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }
    
    public LocalDateTime getDateTraitement() {
        return dateTraitement;
    }
    
    public void setDateTraitement(LocalDateTime dateTraitement) {
        this.dateTraitement = dateTraitement;
    }
    
    public String getCommentaireTraitement() {
        return commentaireTraitement;
    }
    
    public void setCommentaireTraitement(String commentaireTraitement) {
        this.commentaireTraitement = commentaireTraitement;
    }
    
    @Override
    public String toString() {
        return "Remboursement{" +
                "id=" + id +
                ", transactionId=" + transactionId +
                ", montantRembourse=" + montantRembourse +
                ", motif='" + motif + '\'' +
                ", statut=" + statut +
                ", compteClientId=" + compteClientId +
                ", codeMarchand=" + codeMarchand +
                ", dateDemande=" + dateDemande +
                ", dateTraitement=" + dateTraitement +
                ", commentaireTraitement='" + commentaireTraitement + '\'' +
                '}';
    }
}