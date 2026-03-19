package com.proyect.aumno.Alumno.Controller;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Helpers.AlumnoHelper;
import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Service.AlumnoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Set;


import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(AlumnoController.class)
public class AlumnoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlumnoService alumnoService;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void getMostrarTodosAlumnos_Ok() throws Exception {
        List<AlumnoDTO> alumnoDTOS = AlumnoHelper.alumnoDTOS();
        when(alumnoService.obtenerTodosLosAlumnos()).thenReturn(alumnoDTOS);
        mockMvc.perform(get("/alumnos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Alejandro"));
    }

    @Test
    void getFiltrarDni_Ok() throws Exception {
        AlumnoDTO alumnoDTO = AlumnoHelper.alumnoDTO_1();
        when(alumnoService.obtenerAlumnosPorDni("12345678")).thenReturn(alumnoDTO);
        mockMvc.perform(get("/alumnos/12345678"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Alejandro"));

    }

    @Test
    void postCreacionAlumno_Ok() throws Exception {
        AlumnoDTO alumnoDTO = AlumnoHelper.alumnoDTO_1();
        mockMvc.perform(post("/alumnos")
                .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(alumnoDTO))
                ).andExpect(status().isOk());
        verify(alumnoService).crearAlumno(any());
    }

    @Test
    void putAlumno_ok() throws Exception {
        AlumnoDTO alumnoDTO = AlumnoHelper.alumnoDTO_1();
        mockMvc.perform(put("/alumnos/12345678")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(alumnoDTO)))
                .andExpect(status().isOk());

        verify(alumnoService)
                .modificarAlumno(any(), eq("12345678"));

    }

    @Test
    void eliminarAlumno_ok() throws Exception {

        mockMvc.perform(delete("/alumnos/12345678"))
                .andExpect(status().isOk());

        verify(alumnoService)
                .eliminarAlumnoEstadoFalse("12345678");
    }

    @Test
    void listarCursos_ok() throws Exception {

        CursoDTO curso = new CursoDTO();
        curso.setNombreCurso("Java");

        when(alumnoService.cursosDto())
                .thenReturn(List.of(curso));

        mockMvc.perform(get("/alumnos/cursos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombreCurso").value("Java"));
    }

    @Test
    void asignarCursosAlumno_ok() throws Exception {

        mockMvc.perform(post("/alumnos/cursos/12345678")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                Set.of("Java", "Spring")
                        )))
                .andExpect(status().isOk());

        verify(alumnoService)
                .crearAlumnosCurso(eq("12345678"), anySet());
    }
}
