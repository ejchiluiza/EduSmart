package com.espe_plus.web.controller;
import com.espe_plus.domain.service.EduSmartAIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/edusmart")
public class MarketingController {

    private final EduSmartAIService eduSmartAIService;

    public MarketingController(EduSmartAIService eduSmartAIService) {
        this.eduSmartAIService = eduSmartAIService;
    }

    @GetMapping("/publicidad")
    public String obtenerPublicidad(@RequestParam String tema, @RequestParam String audiencia) {
        return eduSmartAIService.generarAnuncio(tema, audiencia);
    }
}