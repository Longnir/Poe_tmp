package org.example.poe.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "challenge", uniqueConstraints = @UniqueConstraint(name = "uk___challenge___nom", columnNames = {"nom"}))
public class Challenge extends AbstractEntity<Long> {
    // ---------- Attributs ----------
    @Getter
    @Setter
    @Column(name = "reward_points", nullable = false)
    private Integer rewardPoints;
    
    
    @Column(name = "description", nullable = false)
    @Size(max = 255, message = "la description doit faire 255 caractères max")
    private String desc;
    
    @Getter
    @Setter
    @Column(name = "nom", nullable = false, unique = true)
    @Size(min = 1, max = 100, message = "le nom doit faire entre 1 et 100 caractères")
    private String nom;
    // ---------- Fin Attributs ----------
    
    
    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Challenge challenge = (Challenge) o;
        return Objects.equals(nom, challenge.nom);
    }
}
