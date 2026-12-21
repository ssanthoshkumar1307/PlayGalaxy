package com.communityandengagement.community.news.repository;

import com.communityandengagement.community.news.entity.News;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface NewsRepository extends MongoRepository <News, String>{

    List<News> findByTitleContainingIgnoreCase(String title);

    // Filter news by category
    List<News> findByCategoryIgnoreCase(String category);
}
