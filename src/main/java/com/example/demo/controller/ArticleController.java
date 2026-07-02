package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/articles")
public class ArticleController {

    @GetMapping
    public String list() {
        return "article/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id) {
        return "article/detail";
    }

    @GetMapping("/create")
    public String create() {
        return "article/create";
    }

    @GetMapping("/edit/{id}")
    public String edit() {
        return "article/edit";
    }

    @GetMapping("/publish/{id}")
    public String publish(@PathVariable Long id) {
        return "article/publish";
    }
}