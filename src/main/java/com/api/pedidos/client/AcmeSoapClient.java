package com.api.pedidos.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class AcmeSoapClient {

    @Value("${acme.url}")
    private String url;

    private final RestTemplate restTemplate;

    public String enviar(String xmlRequest) {

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.TEXT_XML);

        HttpEntity<String> entity =
                new HttpEntity<>(xmlRequest, headers);

        return restTemplate.postForObject(url, entity, String.class);
    }
}