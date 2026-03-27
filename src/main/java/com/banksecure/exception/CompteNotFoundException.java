package com.banksecure.exception;

public class CompteNotFoundException extends RuntimeException {
    public CompteNotFoundException(Long id) {
        super("Compte non trouvé avec l'ID : " + id);
    }
}
