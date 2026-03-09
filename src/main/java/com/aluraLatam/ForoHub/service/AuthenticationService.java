package com.aluraLatam.ForoHub.service;

import com.aluraLatam.ForoHub.domain.usuario.Usuario;
import com.aluraLatam.ForoHub.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("AuthenticationService - Loading user: " + username);

        Usuario usuario = usuarioRepository.findByNombre(username);
        if (usuario == null) {
            System.out.println("AuthenticationService - User not found: " + username);
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        System.out.println("AuthenticationService - User found: " + usuario.getNombre());
        System.out.println("AuthenticationService - User authorities: " + usuario.getAuthorities());

        return usuario;
    }
}