package com.proyect.aumno.Alumno.Helpers;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AlumnoHelper {

    public static CursoDTO cursoDTO()
    {
        return CursoDTO.builder()
                .nombreCurso("Test")
                .creditos(19)
                .activo(true)
                .build();
    }
    public static  AlumnoDTO alumnoDTO_1()
    {
        return AlumnoDTO.builder()
                .dni("12345678")
                .email("a@emeal.nttdata.com")
                .nombre("Alejandro")
                .edad(20)
                .activo(true)
                .creditos(80)
                .apellido("baltodano")
                .nombreCursos(Set.of(cursoDTO()))
                .build();

    }
    public static List<AlumnoDTO> alumnoDTOS(){
        return List.of(alumnoDTO_1());
    }

    public static  AlumnoDTO creacionAlumnoDto_ok()
    {
        return  AlumnoDTO.builder()
                .dni("12345678")
                .nombre("Alejandro")
                .creditos(40)
                .edad(20)
                .nombreCursos(new HashSet<>())
                .build();
    }

    public static AlumnoEntity creacionAlumno_Ok()
    {
        return  AlumnoEntity.builder()
                .dni("12345678")
                .nombre("Alejandro")
                .creditos(40)
                .edad(20)
                .nombreCursos(new HashSet<>())
                .build();
    }

    public static AlumnoDTO modificacionAlumno_Ok()
    {
        return  AlumnoDTO.builder()
                .dni("12345678")
                .nombre("Alejandro2")
                .apellido("Baltodano")
                .email("abaltoda@emeal.nttdata.com")
                .edad(23)
                .nombreCursos(new HashSet<>())
                .build();
    }
}
