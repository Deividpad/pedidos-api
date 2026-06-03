package com.api.pedidos.dto.request;

import jakarta.validation.Valid;
import lombok.Data;

@Data
public class EnviarPedidoRequestDTO {

    @Valid
    private PedidoRequestDTO enviarPedido;
}
