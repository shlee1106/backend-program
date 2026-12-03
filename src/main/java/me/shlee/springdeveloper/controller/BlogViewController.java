package me.shlee.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.shlee.springdeveloper.dao.Article;
import me.shlee.springdeveloper.dto.ArticleResponse;
import me.shlee.springdeveloper.dto.ArticleSponseDTO;
import me.shlee.springdeveloper.dto.ArticleViewResponse;
import me.shlee.springdeveloper.service.BlogService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {
    private final BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model) {
        List<Article> articles = blogService.findAll();
        List<ArticleViewResponse> result =  articles.stream().map(ArticleViewResponse::new).toList();
        model.addAttribute("articles", result);
        return "articleList";
    }
    @GetMapping("/articles/{id}")
    public String findIdArticles(@PathVariable Long id, Model model) {
        // id에 해당 블로그 글 가져오기
        ArticleResponse result = blogService.getById(id);
        model.addAttribute("Date", LocalDate.now());
        model.addAttribute("article", result);
        return "articleView";
    }
}
