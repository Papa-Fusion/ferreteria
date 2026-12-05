package com.ferreteria.ferreteria.repository;

import com.ferreteria.ferreteria.model.Empleado;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    boolean existsByDui(String dui);
    
    boolean existsByDuiAndIdNot(String dui, Long id);
    
    List<Empleado> findByActivoTrue();
}