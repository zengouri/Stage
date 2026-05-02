package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double montant;

    private String type; // VERSEMENT, RETRAIT, VIREMENT

    @Temporal(TemporalType.TIMESTAMP)
    private Date dateTransaction = new Date();

    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}