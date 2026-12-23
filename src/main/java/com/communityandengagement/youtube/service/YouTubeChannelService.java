
package com.communityandengagement.youtube.service;

import com.communityandengagement.youtube.entity.YouTubeChannel;
import com.communityandengagement.youtube.repository.YouTubeChannelRepository;
import org.springframework.stereotype.Service;

@Service
public class YouTubeChannelService {

    private final YouTubeChannelRepository repository;

    public YouTubeChannelService(YouTubeChannelRepository repository) {
        this.repository = repository;
    }

    public YouTubeChannel saveChannel(YouTubeChannel channel) {

        return repository.findByChannelId(channel.getChannelId())
                .map(existing -> {
                    existing.setTitle(channel.getTitle());
                    existing.setDescription(channel.getDescription());
                    existing.setCustomUrl(channel.getCustomUrl());
                    existing.setThumbnailUrl(channel.getThumbnailUrl());
                    existing.setPublishedAt(channel.getPublishedAt());
                    existing.setViewCount(channel.getViewCount());
                    existing.setSubscriberCount(channel.getSubscriberCount());
                    existing.setVideoCount(channel.getVideoCount());

                    return repository.save(existing);
                })
                .orElseGet(() -> repository.save(channel));
    }
}
