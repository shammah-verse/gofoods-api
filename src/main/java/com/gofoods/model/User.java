package com.gofoods.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Data
@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;
    
    private String displayName;
    private String avatarFileId;
    private String bio;
    private String phone;
    
    @Column(unique = true)
    private String email;
    
    private String passwordHash;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Column(columnDefinition = "geometry(Point,4326)")
    private org.locationtech.jts.geom.Point locationGeometry;
    
    private String placeName;

    @Transient
    private com.gofoods.dto.LocationDTO location;

    public com.gofoods.dto.LocationDTO getLocation() {
        if (this.location == null && this.locationGeometry != null) {
            this.location = new com.gofoods.dto.LocationDTO();
            this.location.setPlaceName(this.placeName);
            this.location.setLat(this.locationGeometry.getY());
            this.location.setLng(this.locationGeometry.getX());
        } else if (this.location == null && this.placeName != null) {
            this.location = new com.gofoods.dto.LocationDTO();
            this.location.setPlaceName(this.placeName);
        }
        return this.location;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return passwordHash;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
