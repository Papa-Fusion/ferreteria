package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.Producto;
import com.ferreteria.ferreteria.repository.ProductoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Producto> listarBajoStock() {
        return productoRepository.findProductosBajoStock();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto) {
        boolean duplicado = (producto.getId() == null)
                ? productoRepository.existsByCodigo(producto.getCodigo())
                : productoRepository.existsByCodigoAndIdNot(producto.getCodigo(), producto.getId());

        if (duplicado) {
            throw new RuntimeException("Ya existe un producto con ese código");
        }
        if (producto.getPrecioVenta().compareTo(producto.getPrecioCompra()) < 0) {
            throw new RuntimeException("El precio de venta no puede ser menor al de compra");
        }
        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
    
        // En ProductoService
    public long contar() {
        return productoRepository.count();
    }

}