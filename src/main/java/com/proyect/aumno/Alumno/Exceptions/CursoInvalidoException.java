package com.proyect.aumno.Alumno.Exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_GATEWAY)
public class CursoInvalidoException extends RuntimeException {
    public CursoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
