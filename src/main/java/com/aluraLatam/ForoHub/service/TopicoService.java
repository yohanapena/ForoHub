package com.aluraLatam.ForoHub.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.aluraLatam.ForoHub.domain.topico.Topico;
import com.aluraLatam.ForoHub.domain.topico.TopicoRepository;
import com.aluraLatam.ForoHub.domain.usuario.Usuario;
import com.aluraLatam.ForoHub.domain.usuario.UsuarioRepository;
import com.aluraLatam.ForoHub.domain.curso.Curso;
import com.aluraLatam.ForoHub.domain.curso.CursoRepository;
import com.aluraLatam.ForoHub.dto.topico.TopicoRequest;
import com.aluraLatam.ForoHub.dto.topico.TopicoResponse;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepo;
    private final UsuarioRepository usuarioRepo;
    private final CursoRepository cursoRepo;

    @Autowired
    public TopicoService(TopicoRepository topicoRepo,
                         UsuarioRepository usuarioRepo,
                         CursoRepository cursoRepo) {
        this.topicoRepo = topicoRepo;
        this.usuarioRepo = usuarioRepo;
        this.cursoRepo = cursoRepo;
    }

    public Topico crearTopico(TopicoRequest datos) {
        // validación de duplicados
        if (topicoRepo.existsByTituloAndMensaje(datos.getTitulo(), datos.getMensaje())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tópico duplicado");
        }

        Usuario autor = usuarioRepo.findById(datos.getAutorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Curso curso = cursoRepo.findById(datos.getCursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        Topico topico = new Topico();
        topico.setTitulo(datos.getTitulo());
        topico.setMensaje(datos.getMensaje());
        topico.setFechaCreacion(LocalDateTime.now());
        topico.setStatus("CREADO"); // valor por defecto, podría ser enum
        topico.setAutor(autor);
        topico.setCurso(curso);

        return topicoRepo.save(topico);
    }

    public Page<TopicoResponse> listarTodos(Pageable pageable) {
        return topicoRepo.findAll(pageable)
                .map(TopicoResponse::new);
    }

    public Page<TopicoResponse> buscarPorCurso(String nombreCurso, Pageable pageable) {
        return topicoRepo.buscarPorCurso(nombreCurso, pageable)
                .map(TopicoResponse::new);
    }

    public Page<TopicoResponse> buscarPorCursoYAnio(String nombreCurso, Integer year, Pageable pageable) {
        if (year <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Año inválido");
        }
        return topicoRepo.buscarPorCursoYAnio(nombreCurso, year, pageable)
                .map(TopicoResponse::new);
    }

    public TopicoResponse obtenerDetalle(Long id) {
        if (id == null || id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID de tópico inválido");
        }
        Topico topico = topicoRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));
        return new TopicoResponse(topico);
    }

    public TopicoResponse actualizarTopico(Long id, TopicoRequest datos) {
        if (id == null || id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID de tópico inválido");
        }

        // Verificar que el tópico existe
        Optional<Topico> topicoOptional = topicoRepo.findById(id);
        if (!topicoOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado");
        }

        Topico topicoExistente = topicoOptional.get();

        // Validar que no haya duplicados (solo si título o mensaje cambiaron)
        if (!topicoExistente.getTitulo().equals(datos.getTitulo()) ||
            !topicoExistente.getMensaje().equals(datos.getMensaje())) {
            if (topicoRepo.existsByTituloAndMensaje(datos.getTitulo(), datos.getMensaje())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tópico duplicado");
            }
        }

        // Validar FKs
        Usuario autor = usuarioRepo.findById(datos.getAutorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Curso curso = cursoRepo.findById(datos.getCursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        // Actualizar campos
        topicoExistente.setTitulo(datos.getTitulo());
        topicoExistente.setMensaje(datos.getMensaje());
        topicoExistente.setAutor(autor);
        topicoExistente.setCurso(curso);
        // No actualizamos fechaCreacion ni status

        Topico topicoActualizado = topicoRepo.save(topicoExistente);
        return new TopicoResponse(topicoActualizado);
    }

    public void eliminarTopico(Long id) {
        if (id == null || id <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID de tópico inválido");
        }
        Optional<Topico> topicoOptional = topicoRepo.findById(id);
        if (!topicoOptional.isPresent()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado");
        }
        topicoRepo.deleteById(id);
    }
}