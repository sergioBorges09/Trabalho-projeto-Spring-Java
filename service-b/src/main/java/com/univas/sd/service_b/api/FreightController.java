package com.univas.sd.service_b.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/shipping")
public class FreightController {

    @GetMapping("/quote")
    public Map<String, Object> calculate(@RequestParam String cep, @RequestParam Double weightKg) {
        if (weightKg <= 0) throw new IllegalArgumentException("Peso deve ser > 0");
        if (cep == null || cep.isBlank()) throw new IllegalArgumentException("CEP obrigatório");

        String region = "OUTROS";
        double baseFare = 20.0;

        if (cep.startsWith("30") || cep.startsWith("31")) {
            region = "MG";
            baseFare = 10.0;
        } else if (cep.startsWith("01") || cep.startsWith("02") || cep.startsWith("03") ||
                cep.startsWith("04") || cep.startsWith("05") || cep.startsWith("06") ||
                cep.startsWith("07") || cep.startsWith("08") || cep.startsWith("09")) {
            region = "SP";
            baseFare = 15.0;
        }

        double total = baseFare + (Math.ceil(weightKg) * 2.0);

        return Map.of(
                "cep", cep,
                "weightKg", weightKg,
                "region", region,
                "total", total
        );
    }
}
