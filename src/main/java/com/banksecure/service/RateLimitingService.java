package com.banksecure.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class RateLimitingService {

    private static final int MAX_TENTATIVES = 5;
    private static final long DUREE_BLOCAGE_MS = 15 * 60 * 1000; // 15 min

    private final Map<String, Integer> tentatives = new ConcurrentHashMap<>();
    private final Map<String, Long> tempsBlockage = new ConcurrentHashMap<>();

    public void enregistrerEchec(String ip) {
        int nbEchecs = tentatives.getOrDefault(ip, 0) + 1;
        tentatives.put(ip, nbEchecs);
        
        if (nbEchecs >= MAX_TENTATIVES) {
            tempsBlockage.put(ip, System.currentTimeMillis() + DUREE_BLOCAGE_MS);
        }
    }

    public void reussirAuthentification(String ip) {
        tentatives.remove(ip);
        tempsBlockage.remove(ip);
    }

    public boolean estIpBloquee(String ip) {
        Long tempsDeblocage = tempsBlockage.get(ip);
        if (tempsDeblocage == null) {
            return false;
        }
        
        return System.currentTimeMillis() < tempsDeblocage;
    }

    public long getTempsRestant(String ip) {
        Long tempsDeblocage = tempsBlockage.get(ip);
        if (tempsDeblocage == null) {
            return 0;
        }
        
        long tempsRestant = tempsDeblocage - System.currentTimeMillis();
        return tempsRestant > 0 ? tempsRestant : 0;
    }
}
