package com.proyect.aumno.Alumno.Client.Models;

public record Reply <T>(ReplyStatus status , String message , T body) {
}
