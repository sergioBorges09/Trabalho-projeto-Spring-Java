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
public class GatewayController {

    @Autowired
    private WebClient webClient;

    @GetMapping("/quote")
    public Mono<Map<String, Object>> getQuote(@RequestParam String cep, @RequestParam Double weightKg) {
        return webClient.get()
                .uri(uri -> uri.path("/shipping/quote")
                        .queryParam("cep", cep)
                        .queryParam("weightKg", weightKg).build())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {})
                .map(res -> {
                    Map<String, Object> response = new HashMap<>(res);
                    response.put("source", "service-b"); // Indica sucesso
                    return response;
                })
                .timeout(Duration.ofSeconds(2)) // Timeout obrigatório
                .onErrorReturn(Map.of( // Fallback obrigatório
                        "cep", cep,
                        "weightKg", weightKg,
                        "source", "fallback",
                        "total", 25.0
                ));
    }
}
