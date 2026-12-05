package com.ferreteria.ferreteria.controller;

import com.ferreteria.ferreteria.dto.DetalleVentaDTO;
import com.ferreteria.ferreteria.dto.VentaDTO;
import com.ferreteria.ferreteria.model.DetalleVenta;
import com.ferreteria.ferreteria.model.TipoPago;
import com.ferreteria.ferreteria.model.Venta;
import com.ferreteria.ferreteria.service.ClienteService;
import com.ferreteria.ferreteria.service.EmpleadoService;
import com.ferreteria.ferreteria.service.ProductoService;
import com.ferreteria.ferreteria.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;
    private final ClienteService clienteService;
    private final EmpleadoService empleadoService;
    private final ProductoService productoService;

    public VentaController(VentaService ventaService,
                           ClienteService clienteService,
                           EmpleadoService empleadoService,
                           ProductoService productoService) {
        this.ventaService = ventaService;
        this.clienteService = clienteService;
        this.empleadoService = empleadoService;
        this.productoService = productoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("ventas", ventaService.listar());
        return "ventas/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("venta", new VentaDTO());
        cargarListas(model);
        return "ventas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("venta") VentaDTO dto,
                          BindingResult result,
                          Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            cargarListas(model);
            return "ventas/formulario";
        }
        try {
            Venta venta = new Venta();
            venta.setTipoPago(dto.getTipoPago());
            venta.setEmpleado(empleadoService.buscarPorId(dto.getEmpleadoId()));
            if (dto.getClienteId() != null) {
                venta.setCliente(clienteService.buscarPorId(dto.getClienteId()));
            }

            for (DetalleVentaDTO linea : dto.getDetalles()) {
                if (linea == null || linea.getProductoId() == null) {
                    continue; // filas vacías o eliminadas en el formulario
                }
                DetalleVenta detalle = new DetalleVenta();
                detalle.setProducto(productoService.buscarPorId(linea.getProductoId()));
                detalle.setCantidad(linea.getCantidad());
                venta.agregarDetalle(detalle);
            }

            Venta guardada = ventaService.registrar(venta);
            flash.addFlashAttribute("exito", "Venta " + guardada.getNumeroFactura() + " registrada");
            return "redirect:/ventas/ver/" + guardada.getId();
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            cargarListas(model);
            return "ventas/formulario";
        }
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        model.addAttribute("venta", ventaService.buscarPorId(id));
        return "ventas/detalle";
    }

    private void cargarListas(Model model) {
        model.addAttribute("clientes", clienteService.listar());
        model.addAttribute("empleados", empleadoService.listarActivos());
        model.addAttribute("productos", productoService.listar());
        model.addAttribute("tiposPago", TipoPago.values());
    }
}