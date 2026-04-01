package org.example.poe.models.entities;

import java.time.LocalDate;

public final class EntitFactoryFactory {
    // ---------- Constructeur ----------
    private EntitFactoryFactory() {
    
    }
    // ---------- Fin constructeurs ----------
    
    public static League fabriquerLeague(String nom, LocalDate dateDebut) {
        return new League();
    }
}
