package com.api.pedidos.service;

import com.api.pedidos.client.AcmeSoapClient;
import com.api.pedidos.dto.request.EnviarPedidoRequestDTO;
import com.api.pedidos.dto.response.EnviarPedidoResponseDTO;
import com.api.pedidos.dto.response.PedidoResponseDTO;
import com.api.pedidos.exception.BusinessException;
import com.api.pedidos.exception.ExternalServiceException;
import com.api.pedidos.mapper.PedidoMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PedidoServiceImpl.class);

    private final PedidoMapper mapper;

    private final AcmeSoapClient soapClient;

    @Override
    public EnviarPedidoResponseDTO enviarPedido(EnviarPedidoRequestDTO request) {

        LOGGER.info("Processing order {}", request.getEnviarPedido().getNumPedido());
        try {

            String xmlRequest = mapper.buildSoapRequest(request.getEnviarPedido());

            String xmlResponse = soapClient.enviar(xmlRequest);

            String codigo = extract(xmlResponse, "Codigo");

            String mensaje = extract(xmlResponse, "Mensaje");

            if (codigo.isBlank()) {
                throw new BusinessException("Response does not contain Codigo field");
            }

            return new EnviarPedidoResponseDTO( new PedidoResponseDTO( codigo, mensaje));

        } catch (BusinessException ex) {
            throw ex;
        } catch (Exception ex) {
            LOGGER.error("Error consuming ACME service", ex);
            throw new ExternalServiceException( "Error consuming ACME external service", ex);
        }
    }

    private String extract(String xml, String tag) {

        Pattern pattern = Pattern.compile("<" + tag + ">(.*?)</" + tag + ">");

        Matcher matcher = pattern.matcher(xml);

        if (!matcher.find()) {
            throw new BusinessException("Tag '%s' not found in XML response".formatted(tag));
        }
        return matcher.group(1);
    }
}
