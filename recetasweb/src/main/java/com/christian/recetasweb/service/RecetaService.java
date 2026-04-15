package com.christian.recetasweb.service;

import com.christian.recetasweb.model.Receta;

import java.util.List;
import java.util.Optional;

public interface RecetaService {

    List<Receta> findAll();

    Optional<Receta> findById(Long id);

    Receta save(Receta receta);

    void deleteById(Long id);

    List<Receta> findByNombre(String nombre);

    List<Receta> findByCategoria(Long categoriaId);

    List<Receta> findByCompletada(boolean completada);
}