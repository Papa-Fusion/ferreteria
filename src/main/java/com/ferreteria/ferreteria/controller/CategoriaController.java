package com.ferreteria.ferreteria.controller;

import com.ferreteria.ferreteria.dto.CategoriaDTO;
import com.ferreteria.ferreteria.model.Categoria;
import com.ferreteria.ferreteria.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        return "categorias/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("categoria", new CategoriaDTO());
        return "categorias/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("categoria", CategoriaDTO.desdeEntidad(categoriaService.buscarPorId(id)));
        return "categorias/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("categoria") CategoriaDTO dto,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "categorias/formulario";
        }
        try {
            categoriaService.guardar(dto.aEntidad());
            flash.addFlashAttribute("exito", "Categoría guardada correctamente");
            return "redirect:/categorias";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "categorias/formulario";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            categoriaService.eliminar(id);
            flash.addFlashAttribute("exito", "Categoría eliminada");
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "No se puede eliminar: tiene productos asociados");
        }
        return "redirect:/categorias";
    }
}