package com.todopago.backend.model;

import lombok.AllArgsConstructor; 
import lombok.Getter; 
import lombok.NoArgsConstructor; 
import lombok.Setter;

import jakarta.persistence.*; 
import java.time.LocalDateTime;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
@Entity 
@Table(name = "usuarios")
public class Usuario {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @PrePersist 
    protected void onCreate() {
        dateCreation = LocalDateTime.now();
    }
}