package com.ecommerce.remboursement.entity;

public enum StatutRemboursement {
    EN_ATTENTE,     // La demande est en attente de traitement
    TRAITE,         // Le remboursement a été traité et accepté
    REFUSE,         // Le remboursement a été refusé
    ANNULE          // La demande a été annulée
}