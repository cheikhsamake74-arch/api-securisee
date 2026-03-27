package com.banksecure.controller;

import com.banksecure.model.Utilisateur;
import com.banksecure.repository.UtilisateurRepository;
import com.banksecure.security.jwt.JwtService;
import com.banksecure.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;
    private final UtilisateurRepository utilisateurRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
            Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new BadCredentialsException("Utilisateur non trouvé"));

            // Vérification simple du mot de passe (en production, utiliser un AuthenticationManager)
            if (!userDetails.getPassword().equals(request.getPassword())) {
                throw new BadCredentialsException("Mot de passe incorrect");
            }

            String token = jwtService.genererToken(userDetails);

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("email", utilisateur.getEmail());
            response.put("role", utilisateur.getRole());
            response.put("message", "Connexion réussie");

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Échec d'authentification");
            error.put("message", e.getMessage());
            return ResponseEntity.status(401).body(error);
        }
    }

    public static class LoginRequest {
        private String email;
        private String password;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}
