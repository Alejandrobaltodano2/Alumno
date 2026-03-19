package com.proyect.aumno.Alumno.Client.Models.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CursoDTO {

    @Schema(description = "Nombre del curso", example = "1")
    private String nombreCurso;
    @Schema(description = "Créditos del curso", example = "6")
    private Integer creditos;
    @Schema(description = "Indica si el curso está activo", example = "true")
    private Boolean activo;
}
