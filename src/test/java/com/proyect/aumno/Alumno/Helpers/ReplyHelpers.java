package com.proyect.aumno.Alumno.Helpers;

import com.proyect.aumno.Alumno.Client.Models.DTO.CursoDTO;
import com.proyect.aumno.Alumno.Client.Models.Reply;
import com.proyect.aumno.Alumno.Client.Models.ReplyStatus;

public class ReplyHelpers {

    public static <T> Reply<T> ok(T body) {
        return new Reply<>(ReplyStatus.SUCCESS, "Success", body);
    }

    public static <T> Reply<T> ok(String message, T body) {
        return new Reply<>(ReplyStatus.SUCCESS, message, body);
    }

    public static <T> Reply<T> error(String message) {
        return new Reply<>(ReplyStatus.ERROR, message, null);
    }

    public static <T> Reply<T> error(String message, T body) {
        return new Reply<>(ReplyStatus.ERROR, message, body);
    }
}
