package com.examen.pedidos.mapper;

import com.examen.pedidos.dto.response.DetallePedidoResponse;
import com.examen.pedidos.dto.response.PedidoResponse;
import com.examen.pedidos.entity.DetallePedido;
import com.examen.pedidos.entity.Pedido;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoMapper {

    public PedidoResponse toResponse(Pedido pedido){

        PedidoResponse response = new PedidoResponse();

        response.setId(pedido.getId());
        response.setCliente(
                pedido.getCliente().getNombre() +
                        " " +
                        pedido.getCliente().getApellido()
        );

        response.setEstado(
                pedido.getEstado()
        );

        response.setTotal(
                pedido.getTotal()
        );

        List<DetallePedidoResponse> detalles =
                pedido.getDetalles()
                        .stream()
                        .map(this::detalleResponse)
                        .toList();

        response.setDetalles(detalles);

        return response;
    }

    private DetallePedidoResponse detalleResponse(
            DetallePedido detalle){

        DetallePedidoResponse response =
                new DetallePedidoResponse();

        response.setNombreProducto(
                detalle.getNombreProducto());

        response.setCantidad(
                detalle.getCantidad());

        response.setPrecioUnitario(
                detalle.getPrecioUnitario());

        response.setSubtotal(
                detalle.getSubtotal());

        return response;
    }

}
