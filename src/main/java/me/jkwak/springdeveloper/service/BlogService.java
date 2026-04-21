package me.jkwak.springdeveloper.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.jkwak.springdeveloper.dao.Article;
import me.jkwak.springdeveloper.dto.AddArticleRequest;
import me.jkwak.springdeveloper.dto.UpdateArticleRequest;
import me.jkwak.springdeveloper.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {
    private final BlogRepository blogRepository;

    public Article save(AddArticleRequest articleRequest) {
        return blogRepository.save(articleRequest.toEntity());
    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findByID(long id) {
        blogRepository.findById(id)
                .orElseThrow(()->new IllegalArgumentException("not found:" +id));
        return null;
    }

    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id).orElseThrow(()->new IllegalArgumentException("not found:" + id));
        article.update(request.getTitle(), request.getContent());
        return article;
    }

}
