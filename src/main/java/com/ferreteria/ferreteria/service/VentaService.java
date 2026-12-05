package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.DetalleVenta;
import com.ferreteria.ferreteria.model.Producto;
import com.ferreteria.ferreteria.model.Venta;
import com.ferreteria.ferreteria.repository.ProductoRepository;
import com.ferreteria.ferreteria.repository.VentaRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;

    public VentaService(VentaRepository ventaRepository, ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.productoRepository = productoRepository;
    }

    public List<Venta> listar() {
        return ventaRepository.findAllByOrderByFechaDesc();
    }

    public Venta buscarPorId(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @Transactional
    public Venta registrar(Venta venta) {
        if (venta.getDetalles() == null || venta.getDetalles().isEmpty()) {
            throw new RuntimeException("La venta debe tener al menos un producto");
        }

        BigDecimal total = BigDecimal.ZERO;

        for (DetalleVenta detalle : venta.getDetalles()) {
            Producto producto = productoRepository.findById(detalle.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
                throw new RuntimeException("Cantidad inválida para " + producto.getNombre());
            }
            if (producto.getStock() < detalle.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + producto.getNombre()
                        + " (disponible: " + producto.getStock() + ")");
            }

            producto.setStock(producto.getStock() - detalle.getCantidad());

            detalle.setProducto(producto);
            detalle.setPrecioUnitario(producto.getPrecioVenta());
            detalle.setSubtotal(producto.getPrecioVenta()
                    .multiply(BigDecimal.valueOf(detalle.getCantidad())));
            detalle.setVenta(venta);

            total = total.add(detalle.getSubtotal());
        }

        venta.setTotal(total);
        venta.setNumeroFactura(generarNumeroFactura());

        return ventaRepository.save(venta);
    }

    private String generarNumeroFactura() {
        return String.format("F-%06d", ventaRepository.count() + 1);
    }
    
    // imports: java.time.LocalDate, java.time.LocalDateTime, java.time.LocalTime

    public BigDecimal totalVendidoHoy() {
        LocalDate hoy = LocalDate.now();
        return ventaRepository.sumarTotalEntre(hoy.atStartOfDay(), hoy.atTime(LocalTime.MAX));
    }

    public long cantidadVentasHoy() {
        LocalDate hoy = LocalDate.now();
        return ventaRepository.countByFechaBetween(hoy.atStartOfDay(), hoy.atTime(LocalTime.MAX));
    }

    public List<Venta> ultimasVentas() {
        return ventaRepository.findTop5ByOrderByFechaDesc();
    }
}