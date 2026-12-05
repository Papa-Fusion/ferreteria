package com.ferreteria.ferreteria.repository;

import com.ferreteria.ferreteria.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    boolean existsByNit(String nit);
    boolean existsByNitAndIdNot(String nit, Long id);
}