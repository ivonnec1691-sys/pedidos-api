package com.examen.pedidos.service.impl;

import com.examen.pedidos.dto.request.ClienteRequest;
import com.examen.pedidos.dto.response.ClienteResponse;
import com.examen.pedidos.entity.Cliente;
import com.examen.pedidos.exception.ResourceNotFoundException;
import com.examen.pedidos.repository.ClienteRepository;
import com.examen.pedidos.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ClienteResponse crear(ClienteRequest request) {

        Cliente cliente = modelMapper.map(request, Cliente.class);

        cliente.setFechaRegistro(LocalDateTime.now());

        Cliente guardado = clienteRepository.save(cliente);

        return modelMapper.map(guardado, ClienteResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse buscarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Cliente no encontrado"));

        return modelMapper.map(cliente, ClienteResponse.class);
    }
}