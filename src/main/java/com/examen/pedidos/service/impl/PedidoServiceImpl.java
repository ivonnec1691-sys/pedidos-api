package com.examen.pedidos.service.impl;

import com.examen.pedidos.dto.request.PedidoItemRequest;
import com.examen.pedidos.dto.request.PedidoRequest;
import com.examen.pedidos.dto.response.DetallePedidoResponse;
import com.examen.pedidos.dto.response.PedidoResponse;
import com.examen.pedidos.entity.*;
import com.examen.pedidos.exception.PedidoNotFoundException;
import com.examen.pedidos.exception.ResourceNotFoundException;
import com.examen.pedidos.exception.StockInsuficienteException;
import com.examen.pedidos.repository.ClienteRepository;
import com.examen.pedidos.repository.PedidoRepository;
import com.examen.pedidos.repository.ProductoRepository;
import com.examen.pedidos.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    @Override
    @Transactional
    public PedidoResponse crearPedido(PedidoRequest request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado"));

        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .fechaPedido(LocalDateTime.now())
                .estado(EstadoPedido.CREADO)
                .build();

        List<DetallePedido> detalles = new ArrayList<>();

        double totalPedido = 0.0;

        for (PedidoItemRequest item : request.getItems()) {

            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Producto no encontrado"));

            if (item.getCantidad() <= 0) {
                throw new IllegalArgumentException(
                        "Cantidad inválida");
            }

            if (producto.getStock() < item.getCantidad()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para "
                                + producto.getNombre());
            }

            double subtotal =
                    producto.getPrecio() * item.getCantidad();

            producto.setStock(
                    producto.getStock() - item.getCantidad());

            productoRepository.save(producto);

            DetallePedido detalle = DetallePedido.builder()
                    .productoId(producto.getId())
                    .nombreProducto(producto.getNombre())
                    .cantidad(item.getCantidad())
                    .precioUnitario(producto.getPrecio())
                    .subtotal(subtotal)
                    .pedido(pedido)
                    .build();

            detalles.add(detalle);

            totalPedido += subtotal;
        }

        pedido.setDetalles(detalles);
        pedido.setTotal(totalPedido);

        Pedido guardado = pedidoRepository.save(pedido);

        return convertirResponse(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public PedidoResponse buscarPorId(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new PedidoNotFoundException(
                                "Pedido no encontrado"));

        return convertirResponse(pedido);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PedidoResponse> listarPorCliente(Long clienteId) {

        return pedidoRepository.findByClienteId(clienteId)
                .stream()
                .map(this::convertirResponse)
                .toList();
    }

    private PedidoResponse convertirResponse(Pedido pedido) {

        PedidoResponse response = new PedidoResponse();

        response.setId(pedido.getId());

        response.setCliente(
                pedido.getCliente().getNombre()
                        + " "
                        + pedido.getCliente().getApellido());

        response.setEstado(
                pedido.getEstado());

        response.setTotal(
                pedido.getTotal());

        List<DetallePedidoResponse> detalles =
                pedido.getDetalles()
                        .stream()
                        .map(detalle -> {

                            DetallePedidoResponse dto =
                                    new DetallePedidoResponse();

                            dto.setNombreProducto(
                                    detalle.getNombreProducto());

                            dto.setCantidad(
                                    detalle.getCantidad());

                            dto.setPrecioUnitario(
                                    detalle.getPrecioUnitario());

                            dto.setSubtotal(
                                    detalle.getSubtotal());

                            return dto;

                        }).toList();

        response.setDetalles(detalles);

        return response;
    }
}