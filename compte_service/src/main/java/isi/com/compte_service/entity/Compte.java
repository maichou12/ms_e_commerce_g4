package isi.com.compte_service.entity;


import jakarta.persistence.*;
import java.time.LocalDate;

import java.util.UUID;

@Entity
@Table(name = "compte")
       // indexes = {@Index(name = "idx_num_compte", columnList = "num_compte")})
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // UUID unique du compte (num_compte dans ton diagramme)
    @Column(name = "num_compte", nullable = false, unique = true)
    private UUID numCompte;

    // solde du compte
    @Column(name = "solde", nullable = false)
    private Double solde;

    // type du compte: USER / MARCHAND
    @Column(name = "type_compte")
    private String typeCompte;

    // code marchand (nullable)
    @Column(name = "code_marchand")
    private Integer codeMarchand;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    // fk vers user/marchand (optionnel)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "marchand_id")
    private Long marchandId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getNumCompte() {
        return numCompte;
    }

    public void setNumCompte(UUID numCompte) {
        this.numCompte = numCompte;
    }

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }

    public String getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(String typeCompte) {
        this.typeCompte = typeCompte;
    }

    public Integer getCodeMarchand() {
        return codeMarchand;
    }

    public void setCodeMarchand(Integer codeMarchand) {
        this.codeMarchand = codeMarchand;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getMarchandId() {
        return marchandId;
    }

    public void setMarchandId(Long marchandId) {
        this.marchandId = marchandId;
    }

    // equals & hashCode
}
