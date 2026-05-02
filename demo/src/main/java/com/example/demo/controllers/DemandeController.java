package com.example.demo.controllers;

import com.example.demo.entities.Demande;
import com.example.demo.repositories.DemandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

@RestController
@RequestMapping("/api/demandes")
@CrossOrigin("*")
public class DemandeController {

    @Autowired
    private DemandeRepository demandeRepository;

    private final String UPLOAD_DIR = "uploads/";

    @PostMapping("/envoyer")
    public Demande createDemande(
            @RequestParam("nom") String nom,
            @RequestParam("prenom") String prenom,
            @RequestParam("email") String email,
            @RequestParam("telephone") String telephone,
            @RequestParam("adresse") String adresse,
            @RequestParam("situationPro") String situationPro,
            @RequestParam("revenus") double revenus,
            @RequestParam("photoId") MultipartFile photoId,
            @RequestParam("justifResid") MultipartFile justifResid,
            @RequestParam("justifRevenu") MultipartFile justifRevenu,
            @RequestParam("photoRecente") MultipartFile photoRecente,
            @RequestParam("signature") MultipartFile signature) throws IOException {

        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);

        // Sauvegarde des fichiers avec des noms uniques
        String nameId = saveFile(photoId);
        String nameResid = saveFile(justifResid);
        String nameRevenu = saveFile(justifRevenu);
        String namePhoto = saveFile(photoRecente);
        String nameSign = saveFile(signature);

        Demande d = new Demande();
        d.setNom(nom);
        d.setPrenom(prenom);
        d.setEmail(email);
        d.setTelephone(telephone);
        d.setAdresseComplete(adresse);
        d.setSituationPro(situationPro);
        d.setRevenusApproximatifs(revenus);

        d.setPhotoIdentite(nameId);
        d.setJustificatifResid(nameResid);
        d.setJustificatifRevenu(nameRevenu);
        d.setPhotoRecente(namePhoto);
        d.setSignatureNum(nameSign);

        return demandeRepository.save(d);
    }

    private String saveFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Files.copy(file.getInputStream(), Paths.get(UPLOAD_DIR).resolve(fileName));
        return fileName;
    }
}