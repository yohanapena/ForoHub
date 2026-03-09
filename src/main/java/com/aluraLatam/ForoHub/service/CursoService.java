package com.aluraLatam.ForoHub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aluraLatam.ForoHub.domain.curso.Curso;
import com.aluraLatam.ForoHub.domain.curso.CursoRepository;
import com.aluraLatam.ForoHub.dto.curso.CursoRequest;

@Service
public class CursoService {

    private final CursoRepository cursoRepo;

    @Autowired
    public CursoService(CursoRepository cursoRepo) {
        this.cursoRepo = cursoRepo;
    }

    public Curso crearCurso(CursoRequest datos) {
        Curso c = new Curso();
        c.setNombre(datos.getNombre());
        c.setCategoria(datos.getCategoria());
        return cursoRepo.save(c);
    }

    public java.util.List<Curso> listarCursos() {
        return cursoRepo.findAll();
    }
}