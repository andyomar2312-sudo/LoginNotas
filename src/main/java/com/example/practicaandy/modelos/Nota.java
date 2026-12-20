package com.example.practicaandy.modelos;

public class Nota {

    private String estudiante;
    private String asignatura;
    private double calificacion;

    public Nota(String estudiante, String asignatura, double calificacion) {
        this.estudiante = estudiante;
        this.asignatura = asignatura;
        this.calificacion = calificacion;
    }

    public String getEstudiante() { return estudiante; }
    public String getAsignatura() { return asignatura; }
    public double getCalificacion() { return calificacion; }
}
