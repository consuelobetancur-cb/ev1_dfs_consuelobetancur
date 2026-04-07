package com.example.consuelobetancur.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Pedido {

    private int id;

    @NotBlank(message = "el nombre completo del cliente es obligatorio")
    private String nombreCompleto;

    @NotBlank(message = "el rut es obligatorio")
    private String rut;

    @Email(message = "el email es obligatorio")
    private String email;

    @NotBlank(message = "el tipo de pedido es obligatorio")
    private String tipoPedido;

    @NotBlank(message = "el estado es obligatorio")
    private String estado;

    private String fechaPedido;
}
