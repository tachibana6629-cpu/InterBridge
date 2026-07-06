package com.example.demo.controller;

import java.util.List;

import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.entity.ArticleEntity;
import com.example.demo.model.request.article.ArticleStoreInput;
import com.example.demo.repository.ArticleRepository;
import com.example.demo.repository.UserRepository;

@Controller
@RequestMapping("/articles")
public class ArticleController {

    private final ArticleRepository articleRepository;
    private final UserRepository userRepository;

    public ArticleController(
            ArticleRepository articleRepository,
            UserRepository userRepository
    ) {
        this.articleRepository = articleRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<ArticleEntity> articleList = articleRepository.getAll();
        model.addAttribute("articleList", articleList);
        return "article/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        ArticleEntity article = articleRepository.getById(id);
        model.addAttribute("article", article);
        return "article/detail";
    }

    @GetMapping("/create")
    public String create(Model model) {

        model.addAttribute("articleStoreInput", new ArticleStoreInput());

        model.addAttribute(
                "intervieweeList",
                userRepository.getIntervieweeList()
        );

        return "article/create";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id) {
        return "article/edit";
    }

    @GetMapping("/publish/{id}")
    public String publish(@PathVariable Long id) {
        return "article/publish";
    }

    @PostMapping("/store")
    public String store(
            @Validated
            @ModelAttribute ArticleStoreInput articleStoreInput,
            BindingResult br
    ) {

        if (br.hasErrors()) {
            return "article/create";
        }

        ArticleEntity article = new ArticleEntity();

        article.setTitle(articleStoreInput.getTitle());
        article.setSummary(articleStoreInput.getSummary());
        article.setContent(articleStoreInput.getContent());

        article.setIntervieweeId(
                Long.parseLong(articleStoreInput.getIntervieweeId())
        );

        articleRepository.create(article);

        return "redirect:/articles";
    }
}