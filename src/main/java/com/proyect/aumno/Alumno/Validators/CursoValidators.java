package com.proyect.aumno.Alumno.Validators;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Exceptions.AlumnoInvalidoException;

import java.util.List;
import java.util.Set;

public class CursoValidators {

    public static void cursoValidator( Set<String> cursosRepetidos, List<CursoDTO> cursosValidos,  Set<String> nombreCursos)
    {
        if (!cursosRepetidos.isEmpty()) {
            throw new AlumnoInvalidoException(
                    "El alumno ya está matriculado en: " + cursosRepetidos
            );
        }
        if (cursosValidos.isEmpty()) {
            throw new AlumnoInvalidoException("Ningún curso válido encontrado");
        }

        if (cursosValidos.size() != nombreCursos.size()) {
            throw new AlumnoInvalidoException("Uno o más cursos no existen");
        }
    }
}
