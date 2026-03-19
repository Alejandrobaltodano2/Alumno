package com.proyect.aumno.Alumno.Client.Models;

public record Command<T>(CommandType type , Boolean activo, String nombre ,  T body ) {
}
