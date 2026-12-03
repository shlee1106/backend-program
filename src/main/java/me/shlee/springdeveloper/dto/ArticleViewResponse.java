package me.shlee.springdeveloper.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import me.shlee.springdeveloper.dao.Article;

@Getter
@AllArgsConstructor
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;

    public ArticleViewResponse(Article article) {
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
    }

    public static ArticleViewResponse from(Article article) {
        return new ArticleViewResponse(
                article.getId(),
                article.getTitle(),
                article.getTitle()
        );
    }
}
