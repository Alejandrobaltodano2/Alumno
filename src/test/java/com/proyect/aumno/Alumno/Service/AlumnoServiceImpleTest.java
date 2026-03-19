package com.proyect.aumno.Alumno.Service;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Client.Models.Reply;
import com.proyect.aumno.Alumno.Client.Models.ReplyStatus;
import com.proyect.aumno.Alumno.Client.Service.CursoServiceImpl;
import com.proyect.aumno.Alumno.Helpers.AlumnoHelper;
import com.proyect.aumno.Alumno.Helpers.ReplyHelpers;
import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;
import com.proyect.aumno.Alumno.Model.Mappers.AlumnoMapper;
import com.proyect.aumno.Alumno.Repository.AlumnoRepository;
import com.proyect.aumno.Alumno.Service.Impl.AlumnoServiceImple;
import com.proyect.aumno.Alumno.Validators.AlumnoValidator;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import tools.jackson.databind.ObjectMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlumnoServiceImpleTest {

    @Mock
    private AlumnoRepository alumnoRepository;

    @Mock
    private CursoServiceImpl cursoServiceImp;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private AlumnoServiceImple alumnoService;

    @Test
    void deberiaCrearAlumnoCurso() throws Exception {

        String dni = "12345678";
        Set<String> cursos = Set.of("Test");

        AlumnoEntity alumno = AlumnoHelper.creacionAlumno_Ok();

        CursoDTO curso = AlumnoHelper.cursoDTO();

        Reply<?> reply = new Reply<>(
                ReplyStatus.SUCCESS,
                "Cursos encontrados",
                List.of(curso)
        );

        when(alumnoRepository.findByDni(dni))
                .thenReturn(Optional.of(alumno));

        Mockito.<Reply<?>>when(
                cursoServiceImp.postBusquedaCursosAlumno(anySet(), eq(true), any())
        ).thenReturn(reply);

        alumnoService.crearAlumnosCurso(dni, cursos);

        verify(alumnoRepository).save(any(AlumnoEntity.class));
    }

    @Test
    void crearAlumnosCurso_alumnoNoExiste() {

        when(alumnoRepository.findByDni("12345678"))
                .thenReturn(Optional.empty());

        assertThrows(
                EntityNotFoundException.class,
                () -> alumnoService.crearAlumnosCurso(
                        "12345678",
                        Set.of("Java")
                )
        );
    }

    @Test
    void crearAlumno_ok() {

        AlumnoDTO dto = AlumnoHelper.creacionAlumnoDto_ok();

        AlumnoEntity entity = AlumnoHelper.creacionAlumno_Ok();

        try (MockedStatic<AlumnoMapper> mapper =
                     Mockito.mockStatic(AlumnoMapper.class);
             MockedStatic<AlumnoValidator> validator =
                     Mockito.mockStatic(AlumnoValidator.class)) {

            mapper.when(() -> AlumnoMapper.DTOtoEntity(dto))
                    .thenReturn(entity);

            validator.when(() -> AlumnoValidator.isValidAlumno(entity))
                    .thenReturn(true);

            when(alumnoRepository.findByDni("12345678"))
                    .thenReturn(Optional.empty());

            alumnoService.crearAlumno(dto);

            verify(alumnoRepository).save(entity);

            assertEquals(80, entity.getCreditos());
        }
    }

    @Test
    void crearAlumno_alumnoExistente() {

        AlumnoDTO dto = new AlumnoDTO();
        dto.setDni("123");

        AlumnoEntity entity = new AlumnoEntity();

        try (MockedStatic<AlumnoMapper> mapper =
                     Mockito.mockStatic(AlumnoMapper.class);
             MockedStatic<AlumnoValidator> validator =
                     Mockito.mockStatic(AlumnoValidator.class)) {

            mapper.when(() -> AlumnoMapper.DTOtoEntity(dto))
                    .thenReturn(entity);

            validator.when(() -> AlumnoValidator.isValidAlumno(entity))
                    .thenReturn(true);

            when(alumnoRepository.findByDni("123"))
                    .thenReturn(Optional.of(entity));

            assertThrows(
                    IllegalArgumentException.class,
                    () -> alumnoService.crearAlumno(dto)
            );

            verify(alumnoRepository, never()).save(any());
        }
    }

    @Test
    void crearAlumno_datosInvalidos() {

        AlumnoDTO dto = new AlumnoDTO();
        AlumnoEntity entity = new AlumnoEntity();

        try (MockedStatic<AlumnoMapper> mapper =
                     Mockito.mockStatic(AlumnoMapper.class);
             MockedStatic<AlumnoValidator> validator =
                     Mockito.mockStatic(AlumnoValidator.class)) {

            mapper.when(() -> AlumnoMapper.DTOtoEntity(dto))
                    .thenReturn(entity);

            validator.when(() -> AlumnoValidator.isValidAlumno(entity))
                    .thenReturn(false);

            assertThrows(
                    IllegalArgumentException.class,
                    () -> alumnoService.crearAlumno(dto)
            );

            verify(alumnoRepository, never()).save(any());
        }
    }

    @Test
    void modificarAlumno_ok() {


        AlumnoDTO dto = AlumnoHelper.modificacionAlumno_Ok();

        AlumnoEntity alumnoExistente = new AlumnoEntity();
        alumnoExistente.setDni(dto.getDni());

        when(alumnoRepository.findByDni(dto.getDni()))
                .thenReturn(Optional.of(alumnoExistente));

        alumnoService.modificarAlumno(dto, dto.getDni());

        assertEquals("Alejandro2", alumnoExistente.getNombre());
        assertEquals("Baltodano", alumnoExistente.getApellido());
        assertEquals("abaltoda@emeal.nttdata.com", alumnoExistente.getEmail());
        assertEquals(23, alumnoExistente.getEdad());

        verify(alumnoRepository).save(alumnoExistente);
    }

    @Test
    void modificarAlumno_noExiste() {

        String dni = "99999999";

        AlumnoDTO dto = new AlumnoDTO();

        when(alumnoRepository.findByDni(dni))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> alumnoService.modificarAlumno(dto, dni)
        );

        verify(alumnoRepository, never()).save(any());
    }

    @Test
    void eliminarAlumnoEstadoFalse_ok() {


        AlumnoEntity alumno = AlumnoHelper.creacionAlumno_Ok();

        when(alumnoRepository.findByDni(alumno.getDni()))
                .thenReturn(Optional.of(alumno));

        alumnoService.eliminarAlumnoEstadoFalse(alumno.getDni());

        assertFalse(alumno.getActivo());

        verify(alumnoRepository).save(alumno);
    }

    @Test
    void eliminarAlumnoEstadoFalse_noExiste() {

        String dni = "12345678";

        when(alumnoRepository.findByDni(dni))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> alumnoService.eliminarAlumnoEstadoFalse(dni)
        );

        verify(alumnoRepository, never()).save(any());
    }

    @Test
    void eliminarAlumnoEstadoFalse_dniInvalido() {

        assertThrows(
                IllegalArgumentException.class,
                () -> alumnoService.eliminarAlumnoEstadoFalse("123")
        );
        verify(alumnoRepository, never()).findByDni(any());
    }
}