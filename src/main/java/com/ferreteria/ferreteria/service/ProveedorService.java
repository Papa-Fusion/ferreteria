package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.Proveedor;
import com.ferreteria.ferreteria.repository.ProveedorRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public List<Proveedor> listar() {
        return proveedorRepository.findAll();
    }

    public Proveedor buscarPorId(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));
    }

    public Proveedor guardar(Proveedor proveedor) {
        String nit = proveedor.getNit();
        if (nit != null && !nit.isBlank()) {
            boolean duplicado = (proveedor.getId() == null)
                    ? proveedorRepository.existsByNit(nit)
                    : proveedorRepository.existsByNitAndIdNot(nit, proveedor.getId());
            if (duplicado) {
                throw new RuntimeException("Ya existe un proveedor con ese NIT");
            }
        }
        return proveedorRepository.save(proveedor);
    }

    public void eliminar(Long id) {
        proveedorRepository.deleteById(id);
    }
}