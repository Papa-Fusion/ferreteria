package com.ferreteria.ferreteria.repository;

import com.ferreteria.ferreteria.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByDui(String dui);
    boolean existsByDuiAndIdNot(String dui, Long id);
}