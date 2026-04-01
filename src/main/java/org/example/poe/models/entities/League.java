package org.example.poe.models.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.time.LocalDate;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "league")
@RequiredArgsConstructor
public class League extends AbstractPersistable<Long> {
    // ---------- Attributs ----------
    @OneToMany(mappedBy = "nom", fetch = FetchType.LAZY)
    private final Set<Challenge> lesChallenges = new java.util.HashSet<>();
    
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "league_personnage", joinColumns = @JoinColumn(name = "league_id"))
    @MapKeyColumn(name = "personnage_id")
    @Column(name = "points")
    private final Map<Personnage, Integer> lesPoints = new java.util.HashMap<>();
    @Column(name = "nom", nullable = false, unique = true)
    @Size(min = 5, max = 100, message = "le nom de la league doit faire entre 5 et 100 caractères")
    @NonNull
    @NotNull
    private String nom;
    
    @Column(name = "date_fin")
    private LocalDate dateFin;
    
    @Column(name = "date_debut", nullable = false)
    @NonNull
    @NotNull
    private LocalDate dateDebut;
    // ---------- Fin Attributs ----------
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        League league = (League) o;
        return Objects.equals(nom, league.nom);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }
    
}
