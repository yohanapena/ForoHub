package com.aluraLatam.ForoHub;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.aluraLatam.ForoHub.domain.usuario.Usuario;
import com.aluraLatam.ForoHub.domain.usuario.UsuarioRepository;
import com.aluraLatam.ForoHub.domain.curso.Curso;
import com.aluraLatam.ForoHub.domain.curso.CursoRepository;
import com.aluraLatam.ForoHub.domain.perfil.Perfil;
import com.aluraLatam.ForoHub.domain.perfil.PerfilRepository;

@SpringBootApplication
public class ForoHubApplication {

	public static void main(String[] args) {
		SpringApplication.run(ForoHubApplication.class, args);
	}

	@Bean
	public CommandLineRunner dataInitializer(UsuarioRepository usuarioRepo, CursoRepository cursoRepo, PerfilRepository perfilRepo, PasswordEncoder passwordEncoder) {
		return args -> {
			// Crear perfil ADMIN si no existe
			Perfil adminPerfil = perfilRepo.findByNombre("ADMIN");
			if (adminPerfil == null) {
				adminPerfil = new Perfil("ADMIN");
				perfilRepo.save(adminPerfil);
			}

			// Crear usuario admin si no existe
			if (usuarioRepo.findByNombre("admin") == null) {
				Usuario u = new Usuario();
				u.setNombre("admin");
				u.setCorreoElectronico("admin@example.com");
				u.setContrasena(passwordEncoder.encode("secret"));
				u.getPerfiles().add(adminPerfil);
				usuarioRepo.save(u);
			}

			// Crear curso si no existe
			if (cursoRepo.count() == 0) {
				Curso c = new Curso();
				c.setNombre("Spring Boot");
				c.setCategoria("Backend");
				cursoRepo.save(c);
			}
		};
	}
}
