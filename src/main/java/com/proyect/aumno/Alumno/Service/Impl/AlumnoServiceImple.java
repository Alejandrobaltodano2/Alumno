package com.proyect.aumno.Alumno.Service.Impl;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.stream.Collectors;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Client.Service.CursoServiceImpl;
import com.proyect.aumno.Alumno.Exceptions.AlumnoInvalidoException;
import com.proyect.aumno.Alumno.Exceptions.CursoInvalidoException;
import com.proyect.aumno.Alumno.Validators.CursoValidators;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;
import com.proyect.aumno.Alumno.Model.Mappers.AlumnoMapper;
import com.proyect.aumno.Alumno.Repository.AlumnoRepository;
import com.proyect.aumno.Alumno.Service.AlumnoService;
import com.proyect.aumno.Alumno.Validators.AlumnoValidator;

import static com.proyect.aumno.Alumno.Model.Mappers.AlumnoMapper.convertirBodyACursos;
import static com.proyect.aumno.Alumno.Validators.AlumnoValidator.validarDni;

@Service
@RequiredArgsConstructor
public class AlumnoServiceImple implements AlumnoService {

    private static final int CREDITOS_INICIALES = 80;
    private static final Duration TIMEOUT = Duration.ofSeconds(20);

    private final AlumnoRepository alumnoRepository;
    private final CursoServiceImpl cursoServiceImp;


    @Override
    public void crearAlumnosCurso(String dni, Set<String> nombreCursos)
            throws ExecutionException, InterruptedException, TimeoutException {
        validarDni(dni);

        AlumnoEntity alumno = alumnoRepository.findByDni(dni)
                .orElseThrow(() -> new AlumnoInvalidoException("Alumno no encontrado"));

        List<CursoDTO> cursosValidos = convertirBodyACursos(
                cursoServiceImp.postBusquedaCursosAlumno(nombreCursos, true, TIMEOUT).body()
        );

        cursosValidos.stream()
                .filter(curso -> !curso.getActivo())
                .findAny()
                .ifPresent(curso -> {
                    throw new AlumnoInvalidoException("El curso " + curso.getNombreCurso() + " está inactivo");
                });

        Set<String> cursosRepetidos = nombreCursos.stream()
                .filter(alumno.getNombreCursos()::contains)
                .collect(Collectors.toSet());

        CursoValidators.cursoValidator(cursosRepetidos, cursosValidos, nombreCursos);

        int creditosTotalesCurso = cursosValidos.stream()
                .mapToInt(CursoDTO::getCreditos)
                .sum();

        int nuevosCreditos = alumno.getCreditos() - creditosTotalesCurso;
        if (nuevosCreditos < 0) {
            throw new AlumnoInvalidoException("Créditos insuficientes");
        }

        Set<String> cursosAlumno = new HashSet<>(Optional.ofNullable(alumno.getNombreCursos()).orElseGet(HashSet::new));
        cursosAlumno.addAll(cursosValidos.stream().map(CursoDTO::getNombreCurso).collect(Collectors.toSet()));

        alumno.setNombreCursos(cursosAlumno);
        alumno.setCreditos(nuevosCreditos);

        alumnoRepository.save(alumno);
    }


    @Override
    public void crearAlumno(AlumnoDTO alumnoDto) {
        AlumnoEntity alumno = AlumnoMapper.DTOtoEntity(alumnoDto);

        if (!AlumnoValidator.isValidAlumno(alumno)) {
            throw new AlumnoInvalidoException("Datos del alumno no válidos");
        }

        alumnoRepository.findByDni(alumnoDto.getDni())
                .ifPresentOrElse(
                        a -> { throw new AlumnoInvalidoException("Alumno ya registrado con el mismo DNI"); },
                        () -> {
                            alumno.setActivo(true);
                            alumno.setCreditos(CREDITOS_INICIALES);
                            alumnoRepository.save(alumno);
                        }
                );
    }

    @Override
    public void modificarAlumno(AlumnoDTO alumnoDto, String dni) {
        validarDni(dni);

        if (!AlumnoValidator.isValidAlumno(AlumnoMapper.DTOtoEntity(alumnoDto))) {
            throw new AlumnoInvalidoException("Datos del alumno no válidos");
        }

        AlumnoEntity alumno = alumnoRepository.findByDni(dni)
                .orElseThrow(() -> new AlumnoInvalidoException("Alumno no encontrado"));

        alumno.setNombre(alumnoDto.getNombre());
        alumno.setApellido(alumnoDto.getApellido());
        alumno.setEmail(alumnoDto.getEmail());
        alumno.setEdad(alumnoDto.getEdad());

        alumnoRepository.save(alumno);
    }

    @Override
    public void eliminarAlumnoEstadoFalse(String dni) {
        validarDni(dni);

        AlumnoEntity alumno = alumnoRepository.findByDni(dni)
                .orElseThrow(() -> new AlumnoInvalidoException("Alumno no encontrado"));

        alumno.setActivo(false);
        alumnoRepository.save(alumno);
    }

    @Override
    public List<AlumnoDTO> obtenerTodosLosAlumnos()
            throws ExecutionException, InterruptedException, TimeoutException {

        List<AlumnoEntity> alumnos = alumnoRepository.findAll();

        Set<String> nombresCursos = alumnos.stream()
                .flatMap(a -> a.getNombreCursos().stream())
                .collect(Collectors.toSet());

        List<CursoDTO> cursos = convertirBodyACursos(
                cursoServiceImp.postBusquedaCursosAlumno(nombresCursos,true, TIMEOUT).body()
        );

        return alumnos.stream()
                .map(alumno -> {
                    AlumnoDTO dto = AlumnoMapper.EntitytoDTO(alumno);
                    Set<CursoDTO> cursosAlumno = cursos.stream()
                            .filter(c -> alumno.getNombreCursos().contains(c.getNombreCurso()))
                            .collect(Collectors.toSet());
                    dto.setNombreCursos(cursosAlumno);
                    return dto;
                })
                .toList();
    }

    @Override
    public AlumnoDTO obtenerAlumnosPorDni(String dni)
            throws ExecutionException, InterruptedException, TimeoutException {

        validarDni(dni);

        AlumnoEntity alumno = alumnoRepository.findByDni(dni)
                .orElseThrow(() -> new AlumnoInvalidoException("Alumno no encontrado"));

        AlumnoDTO dto = AlumnoMapper.EntitytoDTO(alumno);

        if (alumno.getNombreCursos() != null && !alumno.getNombreCursos().isEmpty()) {
            List<CursoDTO> cursos = convertirBodyACursos(
                    cursoServiceImp.postBusquedaCursosAlumno(alumno.getNombreCursos(), true,TIMEOUT).body()
            );
            dto.setNombreCursos(new HashSet<>(cursos));
        }

        return dto;
    }

    @Override
    public List<CursoDTO> cursosDto()
            throws ExecutionException, InterruptedException, TimeoutException {
        return convertirBodyACursos(cursoServiceImp.listCursos(true, TIMEOUT).body());
    }



}
