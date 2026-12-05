package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.Cliente;
import com.ferreteria.ferreteria.repository.ClienteRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public Cliente guardar(Cliente cliente) {
        String dui = cliente.getDui();
        if (dui != null && !dui.isBlank()) {
            boolean duplicado = (cliente.getId() == null)
                    ? clienteRepository.existsByDui(dui)
                    : clienteRepository.existsByDuiAndIdNot(dui, cliente.getId());
            if (duplicado) {
                throw new RuntimeException("Ya existe un cliente con ese DUI");
            }
        }
        return clienteRepository.save(cliente);
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
    
    // En ClienteService
    public long contar() {
        return clienteRepository.count();
    }
}