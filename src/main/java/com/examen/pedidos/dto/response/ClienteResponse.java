package com.examen.pedidos.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteResponse {

    private Long id;

    private String nombre;

    private String apellido;

    private String dni;

    private String correo;

}