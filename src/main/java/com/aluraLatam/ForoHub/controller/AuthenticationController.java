package com.aluraLatam.ForoHub.controller;

import com.aluraLatam.ForoHub.domain.usuario.Usuario;
import com.aluraLatam.ForoHub.domain.usuario.UsuarioRepository;
import com.aluraLatam.ForoHub.domain.perfil.Perfil;
import com.aluraLatam.ForoHub.domain.perfil.PerfilRepository;
import com.aluraLatam.ForoHub.dto.LoginRequest;
import com.aluraLatam.ForoHub.service.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthenticationController(AuthenticationManager authenticationManager,
                                   TokenService tokenService,
                                   UsuarioRepository usuarioRepository,
                                   PerfilRepository perfilRepository,
                                   PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );

        Authentication authentication = authenticationManager.authenticate(authToken);
        String token = tokenService.generarToken(authentication.getName());

        return ResponseEntity.ok(token);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody LoginRequest registerRequest) {
        // Verificar si el usuario ya existe
        if (usuarioRepository.findByNombre(registerRequest.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Usuario ya existe");
        }

        // Crear nuevo usuario
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(registerRequest.getUsername());
        nuevoUsuario.setCorreoElectronico(registerRequest.getUsername() + "@example.com"); // Simplificado
        nuevoUsuario.setContrasena(passwordEncoder.encode(registerRequest.getPassword()));

        // Asignar perfil USER por defecto
        Perfil userPerfil = perfilRepository.findByNombre("USER");
        if (userPerfil == null) {
            userPerfil = new Perfil("USER");
            perfilRepository.save(userPerfil);
        }
        nuevoUsuario.getPerfiles().add(userPerfil);

        usuarioRepository.save(nuevoUsuario);

        return ResponseEntity.ok("Usuario registrado exitosamente");
    }
}