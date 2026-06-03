package com.api.pedidos.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PedidoRequestDTO {

    @NotBlank(message = "numPedido is required")
    private String numPedido;

    @NotBlank(message = "cantidadPedido is required")
    private String cantidadPedido;

    @NotBlank(message = "codigoEAN is required")
    private String codigoEAN;

    @NotBlank(message = "nombreProducto is required")
    private String nombreProducto;

    @NotBlank(message = "numDocumento is required")
    private String numDocumento;

    @NotBlank(message = "direccion is required")
    private String direccion;
}
