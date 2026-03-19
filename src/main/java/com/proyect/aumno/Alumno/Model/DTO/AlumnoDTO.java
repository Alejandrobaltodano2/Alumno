package com.proyect.aumno.Alumno.Model.DTO;

import java.time.LocalDateTime;
import java.util.Set;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
 public class AlumnoDTO {

    @Schema(description = "DNI del alumno", example = "12345678")
    private String dni;

    @Schema(description = "Nombre del alumno", example = "Alejandro")
    private String nombre;

    @Schema(description = "Apellido del alumno", example = "García")
    private String apellido;

    @Schema(description = "Edad del alumno", example = "25")
    private Integer edad;

    @Schema(description = "Creditos del alumno", example = "80")
    private  Integer  creditos;

    @Schema(description = "Indica si el alumno está activo", example = "true")
    private Boolean activo;

    @Schema(description = "Email del alumno", example = "help@ejemplo.com")
    private String email;

    @Schema(description = "Fecha de registro del alumno", example = "2024-01-01T12:00:00")
    private LocalDateTime fechaRegistro;

    @Schema(description = "Cursos del Alumno", example = "[Ciencia de datos,Programacion Reactiva]")
    private Set<CursoDTO> nombreCursos;
}
