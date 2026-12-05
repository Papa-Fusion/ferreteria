package com.ferreteria.ferreteria.controller;

import com.ferreteria.ferreteria.model.Producto;
import com.ferreteria.ferreteria.service.ClienteService;
import com.ferreteria.ferreteria.service.ProductoService;
import com.ferreteria.ferreteria.service.VentaService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final VentaService ventaService;
    private final ProductoService productoService;
    private final ClienteService clienteService;

    public HomeController(VentaService ventaService,
                          ProductoService productoService,
                          ClienteService clienteService) {
        this.ventaService = ventaService;
        this.productoService = productoService;
        this.clienteService = clienteService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        List<Producto> bajoStock = productoService.listarBajoStock();

        String fecha = LocalDate.now().format(
                DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy", Locale.forLanguageTag("es-SV")));
        fecha = fecha.substring(0, 1).toUpperCase() + fecha.substring(1);

        model.addAttribute("fechaHoy", fecha);
        model.addAttribute("totalHoy", ventaService.totalVendidoHoy());
        model.addAttribute("ventasHoy", ventaService.cantidadVentasHoy());
        model.addAttribute("totalProductos", productoService.contar());
        model.addAttribute("totalClientes", clienteService.contar());
        model.addAttribute("bajoStock", bajoStock);
        model.addAttribute("ultimasVentas", ventaService.ultimasVentas());
        return "inicio";
    }
}