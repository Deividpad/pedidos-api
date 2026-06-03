package com.api.pedidos.service;

import com.api.pedidos.client.AcmeSoapClient;
import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;
import com.api.pedidos.dto.response.PedidoResponseDTO;
import com.api.pedidos.mapper.PedidoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoMapper mapper;

    private final AcmeSoapClient soapClient;

    @Override
    public EnviarPedidoResponseDTO enviarPedido(EnviarPedidoRequestDTO request) {

        String xmlRequest = mapper.buildSoapRequest(request.getEnviarPedido());

        String xmlResponse = soapClient.enviar(xmlRequest);

        String codigo = extract(xmlResponse, "Codigo");

        String mensaje = extract(xmlResponse, "Mensaje");

        return new EnviarPedidoResponseDTO(new PedidoResponseDTO(codigo, mensaje));
    }

    private String extract(String xml, String tag) {

        Pattern pattern = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">");

        Matcher matcher = pattern.matcher(xml);
        return matcher.find() ? matcher.group(1) : "";
    }
}
