package com.aluraLatam.ForoHub.domain.topico;

import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    Optional<Topico> findByTituloAndMensaje(String titulo, String mensaje);
    boolean existsByTituloAndMensaje(String titulo, String mensaje);
    
    // Listado con paginación
    Page<Topico> findAll(Pageable pageable);
    
    // Búsqueda por nombre de curso
    @Query("SELECT t FROM Topico t WHERE t.curso.nombre LIKE %:nombreCurso% ORDER BY t.fechaCreacion ASC")
    Page<Topico> buscarPorCurso(@Param("nombreCurso") String nombreCurso, Pageable pageable);
    
    // Búsqueda por curso y año
    @Query("SELECT t FROM Topico t WHERE t.curso.nombre LIKE %:nombreCurso% AND YEAR(t.fechaCreacion) = :year ORDER BY t.fechaCreacion ASC")
    Page<Topico> buscarPorCursoYAnio(@Param("nombreCurso") String nombreCurso, @Param("year") Integer year, Pageable pageable);
}