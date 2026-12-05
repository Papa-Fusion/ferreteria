package com.ferreteria.ferreteria.dto;

import com.ferreteria.ferreteria.model.TipoPago;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

public class VentaDTO {

    private Long clienteId; // null = consumidor final

    @NotNull(message = "Seleccione el empleado")
    private Long empleadoId;

    @NotNull(message = "Seleccione el tipo de pago")
    private TipoPago tipoPago;

    @Valid
    @NotEmpty(message = "Agregue al menos un producto")
    private List<DetalleVentaDTO> detalles = new ArrayList<>();

    public VentaDTO() {
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getEmpleadoId() {
        return empleadoId;
    }

    public void setEmpleadoId(Long empleadoId) {
        this.empleadoId = empleadoId;
    }

    public TipoPago getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(TipoPago tipoPago) {
        this.tipoPago = tipoPago;
    }

    public List<DetalleVentaDTO> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleVentaDTO> detalles) {
        this.detalles = detalles;
    }

}