package com.communityandengagement.notification.controller;

import com.communityandengagement.notification.dto.RegisterDeviceRequest;
import com.communityandengagement.notification.entity.DeviceToken;
import com.communityandengagement.notification.service.DeviceTokenService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications/devices")
public class DeviceTokenController {

    private final DeviceTokenService service;

    public DeviceTokenController(DeviceTokenService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public DeviceToken registerDevice(
            @RequestBody RegisterDeviceRequest request,
            Authentication authentication) {

        return service.registerToken(
                authentication.getName(),
                request.getToken(),
                request.getPlatform()
        );
    }
}