package com.communityandengagement.community.news.controller;

import com.communityandengagement.community.news.entity.News;
import com.communityandengagement.community.news.service.NewsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/news")
public class NewsController<NewsService> {

    @Autowired
    NewsService newsService;

    @GetMapping("/test")
    public String testNews()
    {
        return "Gaming News API is Working";
    }

    @GetMapping
    public List<News> getAllNews() {
        return newsService.getAllNews();
    }
    @PostMapping
    public News addNews(@Valid @RequestBody News news) {
        return newsService.addNews(news);
    }

    @PutMapping("/{id}")
    public ResponseEntity<News> updateNews(
            @PathVariable String id,
            @RequestBody News news) {

        News updated = newsService.updateNews(id, news);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNews(@PathVariable String id) {

        boolean deleted = newsService.deleteNews(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("News deleted successfully!");
    }
}
