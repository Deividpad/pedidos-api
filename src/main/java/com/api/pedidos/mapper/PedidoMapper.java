package com.api.pedidos.mapper;

import com.api.pedidos.dto.request.PedidoRequestDTO;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public String buildSoapRequest(PedidoRequestDTO request) {

        return """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
                   <soapenv:Header/>
                   <soapenv:Body>
                      <env:EnvioPedidoAcme>
                         <EnvioPedidoRequest>
                            <pedido>%s</pedido>
                            <Cantidad>%s</Cantidad>
                            <EAN>%s</EAN>
                            <Producto>%s</Producto>
                            <Cedula>%s</Cedula>
                            <Direccion>%s</Direccion>
                         </EnvioPedidoRequest>
                      </env:EnvioPedidoAcme>
                   </soapenv:Body>
                </soapenv:Envelope>
                """
                .formatted(
                        request.getNumPedido(),
                        request.getCantidadPedido(),
                        request.getCodigoEAN(),
                        request.getNombreProducto(),
                        request.getNumDocumento(),
                        request.getDireccion()
                );
    }
}
