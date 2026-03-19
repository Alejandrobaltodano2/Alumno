package com.proyect.aumno.Alumno.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(HttpStatus.BAD_REQUEST)
public class AlumnoInvalidoException extends RuntimeException {
    public AlumnoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
