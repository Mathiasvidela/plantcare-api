package com.plantcare.api.dto;

public record UsuarioRequest(
    String nombre,
    String email,
    String telefono
){}
