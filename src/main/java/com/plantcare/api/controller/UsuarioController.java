package com.plantcare.api.controller;

import com.plantcare.api.dto.UsuarioRequest;
import com.plantcare.api.entity.Usuario;
import com.plantcare.api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> RegistrarUsuario(@RequestBody UsuarioRequest request){
        Usuario usuario = usuarioService.registrarUsuario(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(usuario);
    }




}
