package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Data
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numeroCompte; // Le RIB

    private double solde;

    private String typeCompte; // COURANT ou EPARGNE

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCreation = new Date();

    @ManyToOne
    @JoinColumn(name = "user_id") // Crée une clé étrangère propre
    private User proprietaire;
}