package com.api.pedidos.controller;

import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.request.PedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;
import com.api.pedidos.dto.response.PedidoResponseDTO;
import com.api.pedidos.exception.ExternalServiceException;
import com.api.pedidos.service.PedidoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PedidoController.class)
class PedidoControllerTest {

    @Autowired

    private MockMvc mockMvc;

    @Autowired

    private ObjectMapper objectMapper;

    @MockitoBean
    private PedidoService pedidoService;

    @Test
    void shouldReturn200WhenRequestIsValid() throws Exception {

        EnviarPedidoResponseDTO response = new EnviarPedidoResponseDTO(
                new PedidoResponseDTO(   "80375472", "Entregado exitosamente al cliente"));

        when(pedidoService.enviarPedido(any())).thenReturn(response);

        mockMvc.perform(post("/api/pedidos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(buildRequest())))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.enviarPedidoRespuesta.codigoEnvio")
                        .value("80375472"))
                .andExpect(jsonPath("$.enviarPedidoRespuesta.estado")
                        .value("Entregado exitosamente al cliente"));

    }

    @Test
    void shouldReturn400WhenRequestIsInvalid() throws Exception {

        String invalidJson = """
        {
          "enviarPedido": {
            "numPedido": ""
          }
        }
        """;

        mockMvc.perform(
                        post("/api/pedidos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturn502WhenExternalServiceFails() throws Exception {

        when(pedidoService.enviarPedido(any()))
                .thenThrow(
                        new ExternalServiceException(
                                "Error consuming ACME external service"));

        mockMvc.perform(
                        post("/api/pedidos")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(buildRequest())))
                .andExpect(status().isBadGateway())
                .andExpect(
                        jsonPath("$.message")
                                .value("Error consuming ACME external service"));
    }

    private EnviarPedidoRequestDTO buildRequest() {

        PedidoRequestDTO pedido = new PedidoRequestDTO();

        pedido.setNumPedido("75630275");
        pedido.setCantidadPedido("1");
        pedido.setCodigoEAN("00110000765191002104587");
        pedido.setNombreProducto("Armario INVAL");
        pedido.setNumDocumento("1113987400");
        pedido.setDireccion("CR 72B 45 12 APT 301");

        EnviarPedidoRequestDTO request = new EnviarPedidoRequestDTO();
        request.setEnviarPedido(pedido);
        return request;
    }

}