package org.example.poe.models.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Persistable;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.data.util.ProxyUtils;

import java.io.Serializable;

@MappedSuperclass
public abstract class AbstractEntity<PK extends Serializable> implements Persistable<PK> {
    
    
    // ---------- Attributs ----------
    @Nullable
    @Id
    @GeneratedValue
    private PK id;
    // ---------- Fin Attributs ----------
    
    // ---------- Getters ----------
    @Override
    public @Nullable PK getId() {
        return this.id;
    }
    
    @Transient
    @Override
    public boolean isNew() {
        return false;
    }
    // ---------- Fin getters ----------
    
    // ---------- Setters ----------
    protected void setId(@Nullable PK id) {
        this.id = id;
    }
    // ---------- Fin setters ----------
    
    @Override
    public int hashCode() {
        
        int hashCode = 17;
        hashCode += null == getId() ? 0 : getId().hashCode() * 31;
        
        return hashCode;
    }
    
    @Override
    public boolean equals(@Nullable Object obj) {
        
        if (null == obj) {
            return false;
        }
        
        if (this == obj) {
            return true;
        }
        
        if (!getClass().equals(ProxyUtils.getUserClass(obj))) {
            return false;
        }
        
        AbstractPersistable<?> that = (AbstractPersistable<?>) obj;
        
        return this.getId() != null && this.getId().equals(that.getId());
    }
    
    @Override
    public String toString() {
        return String.format("Entity of type %s with id: %s", this.getClass().getName(), getId());
    }
}
