package com.plantcare.api.service;

import com.plantcare.api.dto.UsuarioRequest;
import com.plantcare.api.entity.Usuario;
import com.plantcare.api.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public Usuario registrarUsuario(UsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email()) ) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El email ya está registrado");
        }


        Usuario usuario = new Usuario(
                request.nombre(),
                request.email(),
                request.telefono()
        );

        return usuarioRepository.save(usuario);

    }










}
