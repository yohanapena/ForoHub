package com.aluraLatam.ForoHub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aluraLatam.ForoHub.dto.usuario.UsuarioRequest;
import com.aluraLatam.ForoHub.service.UsuarioService;
import com.aluraLatam.ForoHub.domain.usuario.Usuario;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
@Validated
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody @Valid UsuarioRequest request) {
        Usuario creado = usuarioService.crearUsuario(request);
        return ResponseEntity.ok(creado);
    }

    @GetMapping
    public ResponseEntity<java.util.List<Usuario>> listar() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }
}