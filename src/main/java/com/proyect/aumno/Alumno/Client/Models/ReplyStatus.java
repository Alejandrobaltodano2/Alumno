package com.proyect.aumno.Alumno.Client.Models;

public enum ReplyStatus
{
    SUCCESS,
    ERROR;
    public Boolean isSuccess()
    {
        return this == SUCCESS;
    }
}
