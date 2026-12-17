
package com.communityandengagement.community.news.service;

import com.communityandengagement.community.news.entity.News;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NewsService {

    private final List<News> newsList = new ArrayList<>();

    public List<News> getAllNews() {
        return newsList;
    }

    public News addNews(News news) {
        newsList.add(news);
        return news;
    }
    public News updateNews(String id, News updatedNews) {
        for (News news : newsList) {
            if (news.getId().equals(id)) {
                news.setTitle(updatedNews.getTitle());
                news.setDescription(updatedNews.getDescription());
                news.setCategory(updatedNews.getCategory());
                news.setAuthor(updatedNews.getAuthor());
                return news;
            }
        }
        return null;
    }

    public boolean deleteNews(String id) {
        return newsList.removeIf(news -> news.getId().equals(id));
    }
}
