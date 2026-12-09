package br.edu.unasp.comanda.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
@Tag(name = "Health")
public class HealthController {

    /** Útil para "acordar" o back no plano gratuito antes de gravar o vídeo. */
    @GetMapping
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
