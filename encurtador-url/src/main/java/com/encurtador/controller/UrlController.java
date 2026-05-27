package com.encurtador.controller;

import com.encurtador.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    // Endpoint para encurtar: POST enviando {"url": "http://google.com"}
    @PostMapping("/shorten")
    public Map<String, String> shorten(@RequestBody Map<String, String> request) {
        String code = service.shortenUrl(request.get("url"));
        return Map.of("shortUrl", "http://localhost:8080/" + code);
    }

    // Endpoint de redirecionamento: Acessar no navegador localhost:8080/codigo
    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        String url = service.getOriginalUrl(code);
        response.sendRedirect(url);
    }
}