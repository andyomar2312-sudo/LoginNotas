package com.example.practicaandy;

import com.example.practicaandy.modelos.Usuario;

public class Sesion {

    private static Usuario usuario;

    public static void iniciar(Usuario u) {
        usuario = u;
    }

    public static void cerrar() {
        usuario = null;
    }


    public static Usuario getUsuario() {
        return usuario;
    }



    public static boolean esProfesor() {
        return usuario != null && "PROFESOR".equals(usuario.getPerfil());
    }

    public static boolean esEstudiante() {
        return usuario != null && "ESTUDIANTE".equals(usuario.getPerfil());
    }

    public static void exigirProfesor() {
        if (!esProfesor()) {
            throw new SecurityException("Acceso denegado: solo el profesor puede hacer esto");
        }
    }

    public static void exigirEstudiante() {
        if (!esEstudiante()) {
            throw new SecurityException("Acceso denegado: solo el estudiante puede hacer esto");
        }
    }
}
