package com.examen.pedidos.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductoResponse {

    private Long id;

    private String nombre;

    private String descripcion;

    private Double precio;

    private Integer stock;

}