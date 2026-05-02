package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Data
public class Demande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- Informations Personnelles ---
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String adresseComplete;

    @Temporal(TemporalType.DATE)
    private Date dateNaissance;
    private String lieuNaissance;

    // --- Situation Professionnelle ---
    private String situationPro; // Salarié, Fonctionnaire, Commerçant, Indépendant
    private double revenusApproximatifs;

    // --- Documents (On stocke les noms des fichiers) ---
    private String photoIdentite;      // Pièce d'identité
    private String justificatifResid;  // Justificatif de résidence
    private String justificatifRevenu; // Fiche de paie, Attestation, etc.
    private String documentPro;        // Registre de commerce, Décision nomination, etc.
    private String photoRecente;       // 1 à 2 photos récentes
    private String signatureNum;       // Scan de la signature

    // --- État du dossier ---
    private String statut = "EN_ATTENTE";
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateSoumission = new Date();
}



