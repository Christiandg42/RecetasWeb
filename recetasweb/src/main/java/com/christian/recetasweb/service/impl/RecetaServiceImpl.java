package com.christian.recetasweb.service.impl;

import com.christian.recetasweb.model.Receta;
import com.christian.recetasweb.repository.RecetaRepository;
import com.christian.recetasweb.service.RecetaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository recetaRepository;

    public RecetaServiceImpl(RecetaRepository recetaRepository) {
        this.recetaRepository = recetaRepository;
    }

    @Override
    public List<Receta> findAll() {
        return recetaRepository.findAll();
    }

    @Override
    public Optional<Receta> findById(Long id) {
        return recetaRepository.findById(id);
    }

    @Override
    public Receta save(Receta receta) {
        return recetaRepository.save(receta);
    }

    @Override
    public void deleteById(Long id) {
        recetaRepository.deleteById(id);
    }

    @Override
    public List<Receta> findByNombre(String nombre) {
        return recetaRepository.findByNombreContaining(nombre);
    }

    @Override
    public List<Receta> findByCategoria(Long categoriaId) {
        return recetaRepository.findByCategoriaId(categoriaId);
    }

    @Override
    public List<Receta> findByCompletada(boolean completada) {
        return recetaRepository.findByCompletada(completada);
    }
}