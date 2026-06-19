package com.examen.pedidos.dto.response;

import com.examen.pedidos.entity.EstadoPedido;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class PedidoResponse {

    private Long id;

    private String cliente;

    private LocalDateTime fechaPedido;

    private EstadoPedido estado;

    private Double total;

    private List<DetallePedidoResponse> detalles;

}