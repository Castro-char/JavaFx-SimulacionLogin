/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.josuecastro.model;

/**
 *
 * @author informatica
 */
public class Usuario {
    
    private String nombreUsuario;
    
    private String parword;
    
    private String nombreCompleto;
    
    private Rol rol;

    public Usuario() {
    }

    public Usuario(String nombreUsuario, String parword, String nombreCompleto, Rol rol) {
        this.nombreUsuario = nombreUsuario;
        this.parword = parword;
        this.nombreCompleto = nombreCompleto;
        this.rol = rol;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getParword() {
        return parword;
    }

    public void setParword(String parword) {
        this.parword = parword;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
    
    
    
    
    
}
