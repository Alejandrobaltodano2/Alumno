package com.proyect.aumno.Alumno.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proyect.aumno.Alumno.Model.Entity.AlumnoEntity;

@Repository
public interface AlumnoRepository extends JpaRepository<AlumnoEntity,Integer> {

    Optional<AlumnoEntity> findByDni(String dni);

    Optional<AlumnoEntity> findByEmail(String email);

    Boolean existsByEmail(String email);
    
}
