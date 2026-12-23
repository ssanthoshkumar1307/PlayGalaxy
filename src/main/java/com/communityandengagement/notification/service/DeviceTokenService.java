
package com.communityandengagement.notification.service;

import com.communityandengagement.notification.entity.DeviceToken;
import com.communityandengagement.notification.repository.DeviceTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class DeviceTokenService {

    private final DeviceTokenRepository repository;

    public DeviceTokenService(DeviceTokenRepository repository) {
        this.repository = repository;
    }

    public DeviceToken registerToken(
            String userId, String token, String platform) {

        DeviceToken deviceToken = repository.findByToken(token)
                .orElseGet(DeviceToken::new);

        deviceToken.setUserId(userId);
        deviceToken.setToken(token);
        deviceToken.setPlatform(platform);
        deviceToken.setRegisteredAt(Instant.now());

        return repository.save(deviceToken);
    }
}
