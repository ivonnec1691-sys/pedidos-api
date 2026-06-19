package com.examen.pedidos.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PedidoItemRequest {

    @NotNull(message = "Producto obligatorio")
    private Long productoId;

    @NotNull(message = "Cantidad obligatoria")
    @Positive(message = "La cantidad debe ser mayor a cero")
    private Integer cantidad;

}