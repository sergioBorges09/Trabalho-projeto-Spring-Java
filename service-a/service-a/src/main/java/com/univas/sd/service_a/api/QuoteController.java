package com.univas.sd.service_a.api;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@RestController
public class QuoteController {

    @Autowired
    private WebClient serviceBWebClient; // Nome deve ser igual ao do seu @Bean

    @GetMapping("/quote")
    public Mono<Map<String, Object>> getQuote(@RequestParam String cep, @RequestParam Double weightKg) {
        return serviceBWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/shipping/quote")
                        .queryParam("cep", cep)
                        .queryParam("weightKg", weightKg)
                        .build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .map(res -> {
                    Map<String, Object> response = new HashMap<>(res);
                    response.put("source", "service-b"); // Requisito da Atividade
                    return response;
                })
                .timeout(Duration.ofSeconds(2)) // Requisito: Timeout de 2s
                .onErrorReturn(Map.of( // Requisito: Fallback obrigatório
                        "cep", cep,
                        "weightKg", weightKg,
                        "source", "fallback",
                        "total", 25.0
                ));
    }
}