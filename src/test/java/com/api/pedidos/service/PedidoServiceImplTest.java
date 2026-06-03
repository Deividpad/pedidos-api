package com.api.pedidos.service;

import com.api.pedidos.client.AcmeSoapClient;
import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.request.PedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;
import com.api.pedidos.mapper.PedidoMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PedidoServiceImplTest {

    @Mock
    private PedidoMapper mapper;

    @Mock
    private AcmeSoapClient soapClient;

    @InjectMocks
    private PedidoServiceImpl service;

    @Test
    void shouldReturnResponseSuccessfully() {

        when(mapper.buildSoapRequest(any())).thenReturn("<xml/>");

        when(soapClient.enviar(any()))
                .thenReturn("""
                    <Codigo>80375472</Codigo>
                    <Mensaje>Entregado exitosamente al cliente</Mensaje>
                    """);

        EnviarPedidoResponseDTO response = service.enviarPedido(buildRequest());
        assertEquals("80375472", response.getEnviarPedidoRespuesta().getCodigoEnvio());

    }

    @Test
    void shouldReturnEmptyValuesWhenTagsNotExist() {

        when(mapper.buildSoapRequest(any()))
                .thenReturn("<xml/>");

        when(soapClient.enviar(any()))
                .thenReturn("<xml></xml>");

        EnviarPedidoResponseDTO response =
                service.enviarPedido(buildRequest());

        assertNotNull(response);

        assertEquals(
                "",
                response.getEnviarPedidoRespuesta()
                        .getCodigoEnvio());

        assertEquals(
                "",
                response.getEnviarPedidoRespuesta()
                        .getEstado());
    }


    @Test
    void shouldCallMapperAndSoapClient() {

        when(mapper.buildSoapRequest(any()))
                .thenReturn("<xml/>");

        when(soapClient.enviar(any()))
                .thenReturn("""
                <Codigo>80375472</Codigo>
                <Mensaje>OK</Mensaje>
                """);

        service.enviarPedido(buildRequest());

        verify(mapper).buildSoapRequest(any());

        verify(soapClient).enviar(any());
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