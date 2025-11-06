package com.example.demo.service;

import com.example.demo.entity.Link;
import com.example.demo.repository.LinkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class UrlShorteningService {

    private final LinkRepository linkRepository;

    @Autowired
    public UrlShorteningService(LinkRepository linkRepository) {
        this.linkRepository = linkRepository;
    }

    public String generateShortCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new SecureRandom();
        String code;

        do {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(chars.charAt(random.nextInt(chars.length())));
            }
            code = sb.toString();
        } while (linkRepository.existsByShortCode(code));

        return code;
    }

    public Link shortenUrl(String originalUrl) {
        Link link = new Link();
        link.setOriginalUrl(originalUrl);
        link.setShortCode(generateShortCode());
        link.setCreatedAt(LocalDateTime.now());
        link.setClickCount(0);

        return linkRepository.save(link);
    }

    public Optional<Link> findByShortCode(String shortCode) {
        return linkRepository.findByShortCode(shortCode);
    }

    public Link save(Link link) {
        return linkRepository.save(link);
    }
}