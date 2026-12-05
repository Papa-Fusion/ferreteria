package com.ferreteria.ferreteria.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class DetalleVentaDTO {

    @NotNull(message = "Seleccione un producto")
    private Long productoId;

    @NotNull(message = "Ingrese la cantidad")
    @Min(value = 1, message = "La cantidad mínima es 1")
    private Integer cantidad;

    public DetalleVentaDTO() {
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

}