package com.examen.pedidos.service.impl;

import com.examen.pedidos.dto.request.ProductoRequest;
import com.examen.pedidos.dto.response.ProductoResponse;
import com.examen.pedidos.entity.Producto;
import com.examen.pedidos.repository.ProductoRepository;
import com.examen.pedidos.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ProductoResponse crear(ProductoRequest request) {

        Producto producto = modelMapper.map(request, Producto.class);

        producto.setEstado(true);

        Producto guardado = productoRepository.save(producto);

        return modelMapper.map(guardado, ProductoResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {

        return productoRepository.findAll()
                .stream()
                .map(producto ->
                        modelMapper.map(
                                producto,
                                ProductoResponse.class))
                .toList();
    }
}