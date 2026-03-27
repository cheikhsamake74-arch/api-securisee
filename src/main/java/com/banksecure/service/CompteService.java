package com.banksecure.service;

import com.banksecure.exception.CompteNotFoundException;
import com.banksecure.model.Compte;
import com.banksecure.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository compteRepository;

    // Seul l'admin peut voir tous les comptes
    @PreAuthorize("hasRole('ADMIN')")
    public List<Compte> getTousLesComptes() {
        return compteRepository.findAll();
    }

    // Un client ne voit que SES comptes
    @PreAuthorize("hasRole('CLIENT') and #email == authentication.name")
    public List<Compte> getComptesParClient(String email) {
        return compteRepository.findByProprietaireEmail(email);
    }

    // Admin ou propriétaire du compte
    @PreAuthorize("hasRole('ADMIN') or @securityService.estProprietaire(#id)")
    public Compte getCompteParId(@NonNull Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new CompteNotFoundException(id));
    }
}
