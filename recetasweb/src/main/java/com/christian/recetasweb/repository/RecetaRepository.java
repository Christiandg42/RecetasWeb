package com.christian.recetasweb.repository;

import com.christian.recetasweb.model.Receta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {

    List<Receta> findByNombreContaining(String nombre);

    List<Receta> findByCategoriaId(Long categoriaId);

    List<Receta> findByDificultad(String dificultad);

    List<Receta> findByCompletada(boolean completada);
}