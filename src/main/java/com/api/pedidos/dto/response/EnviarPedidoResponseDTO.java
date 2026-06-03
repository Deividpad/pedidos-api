package com.api.pedidos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnviarPedidoResponseDTO {
    private PedidoResponseDTO enviarPedidoRespuesta;
}
