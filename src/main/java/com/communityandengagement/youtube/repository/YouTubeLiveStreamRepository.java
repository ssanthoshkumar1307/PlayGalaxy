
package com.communityandengagement.youtube.repository;

import com.communityandengagement.youtube.entity.YouTubeLiveStream;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface YouTubeLiveStreamRepository
        extends MongoRepository<YouTubeLiveStream, String> {

    Optional<YouTubeLiveStream> findByBroadcastId(String broadcastId);
}
