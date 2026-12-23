
package com.communityandengagement.notification.repository;

import com.communityandengagement.notification.entity.DeviceToken;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface DeviceTokenRepository
        extends MongoRepository<DeviceToken, String> {

    List<DeviceToken> findByUserId(String userId);

    Optional<DeviceToken> findByToken(String token);
}

