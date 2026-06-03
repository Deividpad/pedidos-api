# ACME Pedidos API

API REST desarrollada en Spring Boot para la integración con el sistema de envío de pedidos ACME mediante transformación de mensajes JSON a XML SOAP y XML SOAP a JSON.

## Tecnologías

- Java 21
- Spring Boot
- Maven
- Lombok
- Bean Validation
- Swagger / OpenAPI
- Docker
- JUnit 5
- Mockito

---

## Arquitectura

```text
controller
service
client
mapper
dto
config
exception
```

---

## Requisitos

- Java 21
- Maven 3.9+
- Docker (opcional)

---

## Ejecutar localmente

### Compilar proyecto

```bash
mvn clean package
```

### Ejecutar aplicación

```bash
java -jar target/pedidos-0.0.1-SNAPSHOT.jar
```

La aplicación quedará disponible en:

```text
http://localhost:8080
```

---

## Swagger

Documentación disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## Docker

### Construir imagen

```bash
docker build -t pedidos-acme .
```

### Ejecutar contenedor

```bash
docker run -p 8080:8080 pedidos-acme
```

---

## Endpoint

### Enviar Pedido

**POST**

```http
/api/pedidos
```

### Request

```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

### Response

```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

---

## Integración Externa

La aplicación consume el siguiente servicio:

```text
https://run.mocky.io/v3/19217075-6d4e-4818-98bc-416d1feb7b84
```

---

## Transformación JSON → XML

### JSON recibido

```json
{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}
```

### XML generado

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
   <soapenv:Header/>
   <soapenv:Body>
      <env:EnvioPedidoAcme>
         <EnvioPedidoRequest>
            <pedido>75630275</pedido>
            <Cantidad>1</Cantidad>
            <EAN>00110000765191002104587</EAN>
            <Producto>Armario INVAL</Producto>
            <Cedula>1113987400</Cedula>
            <Direccion>CR 72B 45 12 APT 301</Direccion>
         </EnvioPedidoRequest>
      </env:EnvioPedidoAcme>
   </soapenv:Body>
</soapenv:Envelope>
```

---

## Transformación XML → JSON

### XML recibido

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
   <soapenv:Header/>
   <soapenv:Body>
      <env:EnvioPedidoAcmeResponse>
         <EnvioPedidoResponse>
            <Codigo>80375472</Codigo>
            <Mensaje>Entregado exitosamente al cliente</Mensaje>
         </EnvioPedidoResponse>
      </env:EnvioPedidoAcmeResponse>
   </soapenv:Body>
</soapenv:Envelope>
```

### JSON generado

```json
{
  "enviarPedidoRespuesta": {
    "codigoEnvio": "80375472",
    "estado": "Entregado exitosamente al cliente"
  }
}
```

---

## Ejecutar Pruebas

```bash
mvn test
```

Las pruebas cubren:

- PedidoServiceImpl
- PedidoMapper
- Transformación XML → JSON
- Integración con cliente SOAP utilizando Mockito

---

## Ejemplo de uso con cURL

```bash
curl --location 'http://localhost:8080/api/pedidos' \
--header 'Content-Type: application/json' \
--data '{
  "enviarPedido": {
    "numPedido": "75630275",
    "cantidadPedido": "1",
    "codigoEAN": "00110000765191002104587",
    "nombreProducto": "Armario INVAL",
    "numDocumento": "1113987400",
    "direccion": "CR 72B 45 12 APT 301"
  }
}'
```

---

## Autor

Prueba técnica desarrollada para proceso de selección Backend Spring Boot.