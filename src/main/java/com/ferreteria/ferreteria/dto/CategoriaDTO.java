package com.ferreteria.ferreteria.dto;

import com.ferreteria.ferreteria.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CategoriaDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80, message = "Máximo 80 caracteres")
    private String nombre;

    @Size(max = 255, message = "Máximo 255 caracteres")
    private String descripcion;

    public CategoriaDTO() {
    }

    // Entidad -> DTO (para llenar el formulario al editar)
    public static CategoriaDTO desdeEntidad(Categoria c) {
        CategoriaDTO dto = new CategoriaDTO();
        dto.setId(c.getId());
        dto.setNombre(c.getNombre());
        dto.setDescripcion(c.getDescripcion());
        return dto;
    }

    // DTO -> Entidad (para guardar)
    public Categoria aEntidad() {
        Categoria c = new Categoria();
        c.setId(id);
        c.setNombre(nombre.trim());
        c.setDescripcion(descripcion);
        return c;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
}