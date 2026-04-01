package org.example.poe.models.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.example.poe.models.entities.references.LabySpecialite;

import java.util.Objects;

@Entity
@Table(name = "personnage", uniqueConstraints = @UniqueConstraint(name = "uk___personnage___pseudo", columnNames = {"pseudo"}))
public class Personnage extends AbstractEntity<Long> {
    
    // ---------- Attributs ----------
    @NonNull
    @NotNull(message = "le niveau ne doit pas être null")
    @Column(name = "level", nullable = false)
    @Getter
    @Setter
    @Max(100)
    private Integer level;
    
    
    @NonNull
    @Column(name = "build")
    @Enumerated(EnumType.STRING)
    @Getter
    @Setter
    private LabySpecialite build;
    
    @NonNull
    @Column(name = "pseudo", unique = true, nullable = false, length = 100)
    @Getter
    @Setter
    @Size(min = 1, max = 100, message = "le pseudo doit faire 100 caractères max")
    private String pseudo;
    
    // ---------- Fin Attributs ----------
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pseudo);
    }
    
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Personnage that = (Personnage) o;
        return Objects.equals(pseudo, that.pseudo);
    }
}
