package com.proyect.aumno.Alumno.Service;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;


public interface AlumnoService {

    void crearAlumnosCurso(String dni, Set<String> nombreCurso  ) throws ExecutionException, InterruptedException, TimeoutException;
    void crearAlumno(AlumnoDTO alumno);
    void modificarAlumno(AlumnoDTO alumno,String dni);
    void eliminarAlumnoEstadoFalse(String dni);
    List<AlumnoDTO> obtenerTodosLosAlumnos() throws ExecutionException, InterruptedException, TimeoutException;
    AlumnoDTO obtenerAlumnosPorDni(String dni) throws ExecutionException, InterruptedException, TimeoutException;
    List<CursoDTO> cursosDto() throws ExecutionException, InterruptedException, TimeoutException;
}
