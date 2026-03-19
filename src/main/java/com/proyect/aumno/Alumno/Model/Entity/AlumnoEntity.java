package com.proyect.aumno.Alumno.Model.Entity;


import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Alumno")
public class AlumnoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "dni", nullable = false,unique = true,length = 8)
    private String dni;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "edad", nullable = false)
    private Integer edad;

    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(name = "creditos")
    private Integer creditos;

    @ElementCollection
    @CollectionTable(
            name = "alumno_cursos",
            joinColumns = @JoinColumn(name = "alumno_id")
    )
    @Column(name = "nombre_curso")
    private Set<String> nombreCursos;
}
