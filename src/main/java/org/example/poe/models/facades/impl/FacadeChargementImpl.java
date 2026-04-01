package org.example.poe.models.facades.impl;

import org.example.poe.models.entities.Challenge;
import org.example.poe.models.entities.League;
import org.example.poe.models.entities.Personnage;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FacadeChargementImpl {
    // ---------- Constructeur ----------
    public FacadeChargementImpl() {
    
    }
    // ---------- Fin constructeurs ----------
    
    private void chargerDonnees() {
        try {
            List<League> lesLigues = null;
            List<Personnage> lesPersonnages = null;
            List<Challenge> lesChallenges = null;
            List<String> lignes = Files.readAllLines(Paths.get(FacadeChargementImpl.class.getResource("/csv/InitPoeLeague.csv").toURI()));
            
            for (String ligne : lignes) {
                String[] colonnes = ligne.split(";");
                switch (colonnes[0]) {
                    case "LEAGUE":
                        
                        break;
                    case "PERSONNAGE":
                        break;
                    case "CHALLENGE":
                        break;
                    default:
                        System.out.println("Type de donnée inconnu : " + colonnes[0]);
                }
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private League creerLeague(String[] colonnes) {
    
    }
    
    public void initialiser() {
        chargerDonnees();
    }
}
