package com.banksecure;

import com.banksecure.model.Role;
import com.banksecure.model.Utilisateur;
import com.banksecure.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ApiSecuriseeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiSecuriseeApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Créer administrateur
            Utilisateur admin = new Utilisateur();
            admin.setEmail("admin@banksecure.com");
            admin.setMotDePasse(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setActif(true);
            utilisateurRepository.save(admin);

            // Créer client
            Utilisateur client = new Utilisateur();
            client.setEmail("client@banksecure.com");
            client.setMotDePasse(passwordEncoder.encode("client123"));
            client.setRole(Role.CLIENT);
            client.setActif(true);
            utilisateurRepository.save(client);

            // Créer auditeur
            Utilisateur auditeur = new Utilisateur();
            auditeur.setEmail("auditor@banksecure.com");
            auditeur.setMotDePasse(passwordEncoder.encode("auditor123"));
            auditeur.setRole(Role.AUDITEUR);
            auditeur.setActif(true);
            utilisateurRepository.save(auditeur);

            System.out.println("✅ Utilisateurs créés avec succès !");
            System.out.println("📧 Admin: admin@banksecure.com / admin123");
            System.out.println("👤 Client: client@banksecure.com / client123");
            System.out.println("👁️ Auditeur: auditor@banksecure.com / auditor123");
        };
    }
}
