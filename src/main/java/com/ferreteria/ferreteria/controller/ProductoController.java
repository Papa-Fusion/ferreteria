package com.ferreteria.ferreteria.controller;

import com.ferreteria.ferreteria.dto.ProductoDTO;
import com.ferreteria.ferreteria.model.Producto;
import com.ferreteria.ferreteria.service.CategoriaService;
import com.ferreteria.ferreteria.service.ProductoService;
import com.ferreteria.ferreteria.service.ProveedorService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;
    private final ProveedorService proveedorService;

    public ProductoController(ProductoService productoService,
                              CategoriaService categoriaService,
                              ProveedorService proveedorService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String buscar, Model model) {
        if (buscar != null && !buscar.isBlank()) {
            model.addAttribute("productos", productoService.buscarPorNombre(buscar));
        } else {
            model.addAttribute("productos", productoService.listar());
        }
        model.addAttribute("buscar", buscar);
        return "productos/lista";
    }

    @GetMapping("/bajo-stock")
    public String bajoStock(Model model) {
        model.addAttribute("productos", productoService.listarBajoStock());
        return "productos/bajo-stock";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new ProductoDTO());
        cargarListas(model);
        return "productos/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", ProductoDTO.desdeEntidad(productoService.buscarPorId(id)));
        cargarListas(model);
        return "productos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("producto") ProductoDTO dto,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            cargarListas(model);
            return "productos/formulario";
        }
        try {
            Producto producto = dto.aEntidad();
            producto.setCategoria(categoriaService.buscarPorId(dto.getCategoriaId()));
            if (dto.getProveedorId() != null) {
                producto.setProveedor(proveedorService.buscarPorId(dto.getProveedorId()));
            }
            productoService.guardar(producto);
            flash.addFlashAttribute("exito", "Producto guardado correctamente");
            return "redirect:/productos";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            cargarListas(model);
            return "productos/formulario";
        }
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            productoService.eliminar(id);
            flash.addFlashAttribute("exito", "Producto eliminado");
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "No se puede eliminar: el producto tiene ventas registradas");
        }
        return "redirect:/productos";
    }

    private void cargarListas(Model model) {
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("proveedores", proveedorService.listar());
    }
}