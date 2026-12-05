package com.ferreteria.ferreteria.service;

import com.ferreteria.ferreteria.model.Categoria;
import com.ferreteria.ferreteria.repository.CategoriaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public Categoria guardar(Categoria categoria) {
        boolean duplicado = (categoria.getId() == null)
                ? categoriaRepository.existsByNombre(categoria.getNombre())
                : categoriaRepository.existsByNombreAndIdNot(categoria.getNombre(), categoria.getId());

        if (duplicado) {
            throw new RuntimeException("Ya existe una categoría con ese nombre");
        }
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}