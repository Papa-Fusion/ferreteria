package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.Empleado;
import com.ferreteria.ferreteria.repository.EmpleadoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    public List<Empleado> listarActivos() {
        return empleadoRepository.findByActivoTrue();
    }

    public Empleado buscarPorId(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    public Empleado guardar(Empleado empleado) {
        boolean duplicado = (empleado.getId() == null)
                ? empleadoRepository.existsByDui(empleado.getDui())
                : empleadoRepository.existsByDuiAndIdNot(empleado.getDui(), empleado.getId());

        if (duplicado) {
            throw new RuntimeException("Ya existe un empleado con ese DUI");
        }
        return empleadoRepository.save(empleado);
    }

    public void desactivar(Long id) {
        Empleado empleado = buscarPorId(id);
        empleado.setActivo(false);
        empleadoRepository.save(empleado);
    }
}