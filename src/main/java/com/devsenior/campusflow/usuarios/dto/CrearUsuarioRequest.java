package com.devsenior.campusflow.usuarios.dto;

import com.devsenior.campusflow.usuarios.model.RolUsuario;

public class CrearUsuarioRequest {

    private String nombre;
    private String apellido;
    private String email;
    private RolUsuario rol;

    public CrearUsuarioRequest() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public void setRol(RolUsuario rol) {
        this.rol = rol;
    }
}
