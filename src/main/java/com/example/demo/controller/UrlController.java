package com.example.demo.controller;

import com.example.demo.entity.Link;
import com.example.demo.service.UrlShorteningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class UrlController {

    private final UrlShorteningService service;

    @Autowired
    public UrlController(UrlShorteningService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/shorten")
    public String shorten(@RequestParam String url, Model model) {
        if (url == null || url.trim().isEmpty()) {
            model.addAttribute("error", "URL не может быть пустым");
            return "index";
        }

        try {
            Link link = service.shortenUrl(url);
            model.addAttribute("shortUrl", "http://localhost:8080/" + link.getShortCode());
            return "result";
        } catch (Exception e) {
            model.addAttribute("error", "Ошибка при сокращении ссылки");
            return "index";
        }
    }

    @GetMapping("/{shortCode}")
    public String redirectToOriginal(@PathVariable String shortCode, RedirectAttributes redirectAttributes) {
        System.out.println("Получен shortCode: " + shortCode);

        Optional<Link> linkOpt = service.findByShortCode(shortCode);
        if (linkOpt.isPresent()) {
            Link link = linkOpt.get();
            System.out.println("Найдена ссылка: " + link.getOriginalUrl());

            link.setClickCount(link.getClickCount() + 1);
            service.save(link);

            return "redirect:" + link.getOriginalUrl();
        } else {
            System.out.println("Ссылка не найдена");
            redirectAttributes.addFlashAttribute("error", "Ссылка не найдена");
            return "redirect:/";
        }
    }
}