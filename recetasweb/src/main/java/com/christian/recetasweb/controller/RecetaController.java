package com.christian.recetasweb.controller;

import com.christian.recetasweb.model.Receta;
import com.christian.recetasweb.service.CategoriaService;
import com.christian.recetasweb.service.RecetaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recetas")
public class RecetaController {

    private final RecetaService recetaService;
    private final CategoriaService categoriaService;

    public RecetaController(RecetaService recetaService, CategoriaService categoriaService) {
        this.recetaService = recetaService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listarRecetas(@RequestParam(required = false) String filtro, Model model) {

        if ("completadas".equals(filtro)) {
            model.addAttribute("recetas", recetaService.findByCompletada(true));
        } else if ("pendientes".equals(filtro)) {
            model.addAttribute("recetas", recetaService.findByCompletada(false));
        } else {
            model.addAttribute("recetas", recetaService.findAll());
        }

        model.addAttribute("filtro", filtro);
        return "recetas/lista";
    }

    @GetMapping("/nueva")
    public String mostrarFormularioNuevaReceta(Model model) {
        model.addAttribute("receta", new Receta());
        model.addAttribute("categorias", categoriaService.findAll());
        return "recetas/formulario";
    }

    @PostMapping("/guardar")
    public String guardarReceta(@Valid @ModelAttribute Receta receta,
                                BindingResult bindingResult,
                                @RequestParam(required = false) Long categoriaId,
                                Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("categorias", categoriaService.findAll());
            return "recetas/formulario";
        }

        if (categoriaId != null) {
            categoriaService.findById(categoriaId).ifPresent(receta::setCategoria);
        } else {
            receta.setCategoria(null);
        }

        recetaService.save(receta);
        return "redirect:/recetas?ok";
    }

    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Receta receta = recetaService.findById(id).orElse(null);

        if (receta == null) {
            return "redirect:/recetas";
        }

        model.addAttribute("receta", receta);
        return "recetas/detalle";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarReceta(@PathVariable Long id, Model model) {
        Receta receta = recetaService.findById(id).orElse(null);

        if (receta == null) {
            return "redirect:/recetas";
        }

        model.addAttribute("receta", receta);
        model.addAttribute("categorias", categoriaService.findAll());
        return "recetas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarReceta(@PathVariable Long id) {
        recetaService.deleteById(id);
        return "redirect:/recetas?ok";
    }

    @GetMapping("/completar/{id}")
    public String completarReceta(@PathVariable Long id) {
        Receta receta = recetaService.findById(id).orElse(null);

        if (receta != null) {
            receta.setCompletada(true);
            recetaService.save(receta);
        }

        return "redirect:/recetas";
    }

    @GetMapping("/descompletar/{id}")
    public String descompletarReceta(@PathVariable Long id) {
        Receta receta = recetaService.findById(id).orElse(null);

        if (receta != null) {
            receta.setCompletada(false);
            recetaService.save(receta);
        }

        return "redirect:/recetas";
    }
}