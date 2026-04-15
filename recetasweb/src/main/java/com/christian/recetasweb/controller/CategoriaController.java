package com.christian.recetasweb.controller;

import com.christian.recetasweb.model.Categoria;
import com.christian.recetasweb.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listarCategorias(@RequestParam(required = false) String error, Model model) {
        model.addAttribute("categorias", categoriaService.findAll());
        model.addAttribute("error", error);
        return "categorias/lista";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNuevaCategoria(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCategoria(@Valid @ModelAttribute Categoria categoria,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "categorias/formulario";
        }

        categoriaService.save(categoria);
        return "redirect:/categorias?ok";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id) {
        try {
            categoriaService.deleteById(id);
            return "redirect:/categorias?ok";
        } catch (DataIntegrityViolationException e) {
            return "redirect:/categorias?error=No se puede eliminar la categoría porque tiene recetas asociadas";
        }
    }
}