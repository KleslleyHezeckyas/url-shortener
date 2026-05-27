package com.encurtador.service;

import com.encurtador.model.Url;
import com.encurtador.repository.UrlRepository;
import com.encurtador.util.Base62;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UrlService {
    @Autowired
    private UrlRepository repository;

    public String shortenUrl(String originalUrl) {
        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url = repository.save(url); // Salva para gerar o ID

        String code = Base62.encode(url.getId());
        url.setShortCode(code);
        repository.save(url); // Atualiza com o código

        return code;
    }

    public String getOriginalUrl(String code) {
        return repository.findByShortCode(code)
                .map(Url::getOriginalUrl)
                .orElseThrow(() -> new RuntimeException("URL não encontrada"));
    }
}