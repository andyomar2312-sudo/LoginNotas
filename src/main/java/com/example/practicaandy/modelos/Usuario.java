package com.example.practicaandy.modelos;

public class Usuario {

    private int id;
    private String usuario;
    private String perfil;
    private int estudianteId;
    private String nombreCompleto;

    public Usuario(int id, String usuario, String perfil,
                   int estudianteId, String nombreCompleto) {
        this.id = id;
        this.usuario = usuario;
        this.perfil = perfil;
        this.estudianteId = estudianteId;
        this.nombreCompleto = nombreCompleto;
    }

    public int getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getPerfil() { return perfil; }
    public int getEstudianteId() { return estudianteId; }
    public String getNombreCompleto() { return nombreCompleto; }
}

