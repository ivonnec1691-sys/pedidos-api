package com.examen.pedidos.controller;

import com.examen.pedidos.dto.request.PedidoRequest;
import com.examen.pedidos.dto.response.PedidoResponse;
import com.examen.pedidos.response.BaseResponse;
import com.examen.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<BaseResponse<PedidoResponse>> crearPedido(
            @Valid @RequestBody PedidoRequest request){

        PedidoResponse response =
                pedidoService.crearPedido(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        BaseResponse.<PedidoResponse>builder()
                                .codigo(201)
                                .mensaje("Pedido creado correctamente")
                                .objeto(response)
                                .build()
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<PedidoResponse>> buscarPorId(
            @PathVariable Long id){

        PedidoResponse response =
                pedidoService.buscarPorId(id);

        return ResponseEntity.ok(
                BaseResponse.<PedidoResponse>builder()
                        .codigo(200)
                        .mensaje("Pedido encontrado")
                        .objeto(response)
                        .build()
        );
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<BaseResponse<List<PedidoResponse>>> listarPorCliente(
            @PathVariable Long clienteId){

        List<PedidoResponse> response =
                pedidoService.listarPorCliente(clienteId);

        return ResponseEntity.ok(
                BaseResponse.<List<PedidoResponse>>builder()
                        .codigo(200)
                        .mensaje("Pedidos encontrados")
                        .objeto(response)
                        .build()
        );
    }
}