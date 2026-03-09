package com.aluraLatam.ForoHub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aluraLatam.ForoHub.dto.topico.TopicoRequest;
import com.aluraLatam.ForoHub.dto.topico.TopicoResponse;
import com.aluraLatam.ForoHub.service.TopicoService;
import com.aluraLatam.ForoHub.domain.topico.Topico;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/topicos")
@Validated
public class TopicoController {

    private final TopicoService topicoService;

    @Autowired
    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @PostMapping
    public ResponseEntity<Topico> registrarTopico(@RequestBody @Valid TopicoRequest request) {
        Topico creado = topicoService.crearTopico(request);
        return ResponseEntity.ok(creado);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponse>> listarTodos(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<TopicoResponse> topicos = topicoService.listarTodos(pageable);
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/buscar")
    public ResponseEntity<Page<TopicoResponse>> buscar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer year,
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {

        if (curso != null && year != null) {
            Page<TopicoResponse> topicos = topicoService.buscarPorCursoYAnio(curso, year, pageable);
            return ResponseEntity.ok(topicos);
        } else if (curso != null) {
            Page<TopicoResponse> topicos = topicoService.buscarPorCurso(curso, pageable);
            return ResponseEntity.ok(topicos);
        } else {
            // Si no hay parámetros, retorna todos
            Page<TopicoResponse> topicos = topicoService.listarTodos(pageable);
            return ResponseEntity.ok(topicos);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> obtenerDetalle(@PathVariable Long id) {
        TopicoResponse topico = topicoService.obtenerDetalle(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> actualizarTopico(@PathVariable Long id, @RequestBody @Valid TopicoRequest request) {
        TopicoResponse topicoActualizado = topicoService.actualizarTopico(id, request);
        return ResponseEntity.ok(topicoActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}