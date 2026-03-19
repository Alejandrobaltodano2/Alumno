package com.proyect.aumno.Alumno.Model.Mappers;



import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Exceptions.CursoInvalidoException;
import com.proyect.aumno.Alumno.Model.DTO.AlumnoDTO;
import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

public class AlumnoMapper {


    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static AlumnoDTO EntitytoDTO(AlumnoEntity alumno) {
        if (alumno == null) {
            return null;
        }
        AlumnoDTO dto = new AlumnoDTO();
        dto.setNombre(alumno.getNombre());
        dto.setDni(alumno.getDni());
        dto.setActivo(alumno.getActivo());
        dto.setCreditos(alumno.getCreditos());
        dto.setEdad(alumno.getEdad());
        dto.setApellido(alumno.getApellido());
        dto.setEmail(alumno.getEmail());
        dto.setFechaRegistro(alumno.getFechaRegistro());

        return dto;
    }

    public static AlumnoEntity DTOtoEntity(AlumnoDTO dto) {
        if (dto == null) {
            return null;
        }
        AlumnoEntity alumno = new AlumnoEntity();
        alumno.setNombre(dto.getNombre());
        alumno.setDni(dto.getDni());
        alumno.setActivo(dto.getActivo());
        alumno.setEdad(dto.getEdad());
        alumno.setCreditos(dto.getCreditos());
        alumno.setApellido(dto.getApellido());
        alumno.setEmail(dto.getEmail());
        alumno.setFechaRegistro(dto.getFechaRegistro());
        return alumno;
    }

    public static List<CursoDTO> convertirBodyACursos(Object body) {
        if (body == null) {
            throw new CursoInvalidoException("Servicio de cursos no disponible");
        }
        if (!(body instanceof List<?>)) {
            throw new CursoInvalidoException(
                    "Formato inválido: se esperaba List pero llegó " + body.getClass().getSimpleName()
            );
        }


        return  ((List<?>) body).stream()
                .map(item -> objectMapper.convertValue(item, CursoDTO.class))
                .collect(Collectors.toList());
    }

}
