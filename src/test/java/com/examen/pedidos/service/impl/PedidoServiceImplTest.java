package com.examen.pedidos.service.impl;

import com.examen.pedidos.dto.request.PedidoItemRequest;
import com.examen.pedidos.dto.request.PedidoRequest;
import com.examen.pedidos.dto.response.PedidoResponse;
import com.examen.pedidos.entity.Cliente;
import com.examen.pedidos.entity.EstadoPedido;
import com.examen.pedidos.entity.Pedido;
import com.examen.pedidos.entity.Producto;
import com.examen.pedidos.exception.PedidoNotFoundException;
import com.examen.pedidos.exception.StockInsuficienteException;
import com.examen.pedidos.repository.ClienteRepository;
import com.examen.pedidos.repository.PedidoRepository;
import com.examen.pedidos.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private PedidoServiceImpl pedidoService;

    @Test
    void crearPedido_cuandoDatosSonValidos_retornaPedidoCreado() {

        Cliente cliente = Cliente.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Perez")
                .build();

        Producto producto = Producto.builder()
                .id(1L)
                .nombre("Laptop")
                .precio(2000.0)
                .stock(10)
                .estado(true)
                .build();

        PedidoItemRequest item = new PedidoItemRequest();
        item.setProductoId(1L);
        item.setCantidad(2);

        PedidoRequest request = new PedidoRequest();
        request.setClienteId(1L);
        request.setItems(List.of(item));

        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(cliente));

        when(productoRepository.findById(1L))
                .thenReturn(Optional.of(producto));

        when(pedidoRepository.save(any(Pedido.class)))
                .thenAnswer(invocation -> {

                    Pedido pedido = invocation.getArgument(0);

                    pedido.setId(1L);

                    return pedido;
                });

        PedidoResponse response =
                pedidoService.crearPedido(request);

        assertNotNull(response);

        assertEquals(1L, response.getId());

        assertEquals(4000.0, response.getTotal());

        assertEquals(EstadoPedido.CREADO, response.getEstado());

        verify(clienteRepository).findById(1L);

        verify(productoRepository).findById(1L);

        verify(pedidoRepository).save(any(Pedido.class));
    }

    @Test
    void crearPedido_cuandoStockEsInsuficiente_lanzaStockInsuficienteException() {

        Cliente cliente = Cliente.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Perez")
                .build();

        Producto producto = Producto.builder()
                .id(1L)
                .nombre("Laptop")
                .precio(2000.0)
                .stock(1)
                .estado(true)
                .build();

        PedidoItemRequest item = new PedidoItemRequest();
        item.setProductoId(1L);
        item.setCantidad(5);

        PedidoRequest request = new PedidoRequest();
        request.setClienteId(1L);
        request.setItems(List.of(item));

        when(clienteRepository.findById(1L))
                .thenReturn(Optional.of(cliente));

        when(productoRepository.findById(1L))
                .thenReturn(Optional.of(producto));

        assertThrows(
                StockInsuficienteException.class,
                () -> pedidoService.crearPedido(request)
        );

        verify(pedidoRepository, never())
                .save(any());

        verify(productoRepository, never())
                .save(any());
    }

    @Test
    void buscarPedido_cuandoNoExiste_lanzaPedidoNotFoundException() {

        when(pedidoRepository.findById(100L))
                .thenReturn(Optional.empty());

        assertThrows(
                PedidoNotFoundException.class,
                () -> pedidoService.buscarPorId(100L)
        );

        verify(pedidoRepository)
                .findById(100L);
    }
}