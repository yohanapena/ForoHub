package com.aluraLatam.ForoHub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aluraLatam.ForoHub.dto.curso.CursoRequest;
import com.aluraLatam.ForoHub.service.CursoService;
import com.aluraLatam.ForoHub.domain.curso.Curso;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cursos")
@Validated
public class CursoController {

    private final CursoService cursoService;

    @Autowired
    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody @Valid CursoRequest request) {
        Curso creado = cursoService.crearCurso(request);
        return ResponseEntity.ok(creado);
    }

    @GetMapping
    public ResponseEntity<java.util.List<Curso>> listar() {
        return ResponseEntity.ok(cursoService.listarCursos());
    }
}