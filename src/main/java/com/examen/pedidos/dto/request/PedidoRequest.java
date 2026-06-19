package com.examen.pedidos.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PedidoRequest {

    @NotNull(message = "Cliente obligatorio")
    private Long clienteId;

    @Valid
    @NotEmpty(message = "Debe existir al menos un producto")
    private List<PedidoItemRequest> items;

}