package com.api.pedidos.service;

import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;

public interface PedidoService {
    EnviarPedidoResponseDTO enviarPedido(EnviarPedidoRequestDTO request);
}
