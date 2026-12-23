
package com.communityandengagement.youtube.repository;

import com.communityandengagement.youtube.entity.YouTubeChannel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface YouTubeChannelRepository
        extends MongoRepository<YouTubeChannel, String> {

    Optional<YouTubeChannel> findByChannelId(String channelId);
}
