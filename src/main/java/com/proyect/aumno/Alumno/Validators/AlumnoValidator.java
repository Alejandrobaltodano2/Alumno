package com.proyect.aumno.Alumno.Validators;

import com.proyect.aumno.Alumno.Exceptions.AlumnoInvalidoException;
import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;


public class AlumnoValidator {

    public static boolean isValidAlumno(AlumnoEntity alumno) {

        if (alumno == null)
            return false;

        if (alumno.getNombre() == null || alumno.getNombre().isBlank())
            return false;

        if (!esSoloLetras(alumno.getNombre()))
            return false;

        if (alumno.getApellido() == null || alumno.getApellido().isBlank())
            return false;

        if (!esSoloLetras(alumno.getApellido()))
            return false;

        if (alumno.getEmail() == null || alumno.getEmail().isBlank() ||
                !EmailValidator.isValidEmail(alumno.getEmail()))
            return false;

        if (alumno.getEdad() <= 10)
            return false;

        validarDni(alumno.getDni());

        return true;
    }

    private static boolean esSoloLetras(String texto) {
        return texto != null && texto.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$");
    }

    public static void validarDni(String dni) {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new AlumnoInvalidoException("El DNI debe contener exactamente 8 dígitos");
        }
    }
}