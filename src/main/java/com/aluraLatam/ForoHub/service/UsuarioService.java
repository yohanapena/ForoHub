package com.aluraLatam.ForoHub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aluraLatam.ForoHub.domain.usuario.Usuario;
import com.aluraLatam.ForoHub.domain.usuario.UsuarioRepository;
import com.aluraLatam.ForoHub.dto.usuario.UsuarioRequest;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;

    @Autowired
    public UsuarioService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    public Usuario crearUsuario(UsuarioRequest datos) {
        Usuario u = new Usuario();
        u.setNombre(datos.getNombre());
        u.setCorreoElectronico(datos.getCorreoElectronico());
        u.setContrasena(datos.getContrasena());
        return usuarioRepo.save(u);
    }

    public java.util.List<Usuario> listarUsuarios() {
        return usuarioRepo.findAll();
    }
}