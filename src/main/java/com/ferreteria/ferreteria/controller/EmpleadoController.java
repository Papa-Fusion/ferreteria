package com.ferreteria.ferreteria.controller;

import com.ferreteria.ferreteria.model.Cargo;
import com.ferreteria.ferreteria.model.Empleado;
import com.ferreteria.ferreteria.service.EmpleadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("empleados", empleadoService.listar());
        return "empleados/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("empleado", new Empleado());
        model.addAttribute("cargos", Cargo.values());
        return "empleados/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("empleado", empleadoService.buscarPorId(id));
        model.addAttribute("cargos", Cargo.values());
        return "empleados/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Empleado empleado, Model model, RedirectAttributes flash) {
        try {
            empleadoService.guardar(empleado);
            flash.addFlashAttribute("exito", "Empleado guardado correctamente");
            return "redirect:/empleados";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cargos", Cargo.values());
            return "empleados/formulario";
        }
    }

    @PostMapping("/desactivar/{id}")
    public String desactivar(@PathVariable Long id, RedirectAttributes flash) {
        empleadoService.desactivar(id);
        flash.addFlashAttribute("exito", "Empleado desactivado");
        return "redirect:/empleados";
    }
}