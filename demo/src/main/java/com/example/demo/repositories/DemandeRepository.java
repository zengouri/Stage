package com.example.demo.repositories;

import com.example.demo.entities.Demande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandeRepository extends JpaRepository<Demande, Long> {
    // C'est vide, c'est normal ! Spring fait tout le travail.
}