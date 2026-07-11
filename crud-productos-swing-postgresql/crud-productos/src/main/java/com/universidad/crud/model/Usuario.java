package com.universidad.crud.model;

/**
 * Representa un usuario del sistema (para autenticación / login).
 */
public class Usuario {

    private int id;
    private String username;
    private String passwordHash;
    private String nombreCompleto;

    public Usuario() {
    }

    public Usuario(int id, String username, String passwordHash, String nombreCompleto) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
        this.nombreCompleto = nombreCompleto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}
