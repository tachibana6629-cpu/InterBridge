package com.example.demo.controller;

import java.util.List;

import com.example.demo.model.request.article.ArticleUpdateInput;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.entity.ArticleEntity;
import com.example.demo.model.request.article.ArticleStoreInput;
import com.example.demo.security.CustomUserDetailsService;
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

        article.setWriterId(
                CustomUserDetailsService.getCurrentUserId()
        );

        article.setStatus("下書き");

        articleRepository.create(article);

        return "redirect:/articles";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {

        ArticleEntity article = articleRepository.getById(id);

        ArticleUpdateInput articleUpdateInput = new ArticleUpdateInput();

        articleUpdateInput.setTitle(article.getTitle());
        articleUpdateInput.setSummary(article.getSummary());
        articleUpdateInput.setContent(article.getContent());
        articleUpdateInput.setIntervieweeId(
                article.getIntervieweeId().toString()
        );

        model.addAttribute("articleUpdateInput", articleUpdateInput);
        model.addAttribute("intervieweeList", userRepository.getIntervieweeList());
        model.addAttribute("articleId", id);

        return "article/edit";
    }

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable Long id,
            @Validated
            @ModelAttribute("articleUpdateInput") ArticleUpdateInput articleUpdateInput,
            BindingResult br,
            Model model
    ) {

        if (br.hasErrors()) {
            model.addAttribute("intervieweeList", userRepository.getIntervieweeList());
            model.addAttribute("articleId", id);
            return "article/edit";
        }

        ArticleEntity article = new ArticleEntity();

        article.setId(id);
        article.setTitle(articleUpdateInput.getTitle());
        article.setSummary(articleUpdateInput.getSummary());
        article.setContent(articleUpdateInput.getContent());
        article.setIntervieweeId(
                Long.parseLong(articleUpdateInput.getIntervieweeId())
        );

        articleRepository.updateById(article);

        return "redirect:/articles/" + id;
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        articleRepository.deleteById(id);

        return "redirect:/articles";
    }

    @GetMapping("/publish/{id}")
    public String publish(@PathVariable Long id) {
        return "article/publish";
    }
}