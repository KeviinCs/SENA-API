package com.sena.proyectoapi.model;

import jakarta.persistence.*;

/**
 * Esta clase representa la tabla usuarios en la base de datos
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    // Identificador (id) único del usuario
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre de usuario (login)
    @Column(nullable = false, unique = true)
    private String username;

    // Contraseña del usuario
    @Column(nullable = false)
    private String password;

    // Constructor vacío (OBLIGATORIO para JPA)
    public Usuario() {
    }

    // Constructor con datos
    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // GETTERS Y SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
