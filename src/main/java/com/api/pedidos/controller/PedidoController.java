package com.api.pedidos.controller;

import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;
import com.api.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping

    public ResponseEntity<EnviarPedidoResponseDTO> enviarPedido(@Valid @RequestBody EnviarPedidoRequestDTO request) {
        return ResponseEntity.ok(pedidoService.enviarPedido(request));
    }
}
