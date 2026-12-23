
package com.communityandengagement.youtube.controller;

import com.communityandengagement.youtube.entity.YouTubeLiveStream;
import com.communityandengagement.youtube.service.YouTubeLiveStreamService;
import org.springframework.web.bind.annotation.*;
import com.communityandengagement.youtube.dto.CreateLiveStreamRequest;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RestController
@RequestMapping("/api/youtube/live-streams")
public class YouTubeLiveStreamController {

    private final YouTubeLiveStreamService service;

    public YouTubeLiveStreamController(YouTubeLiveStreamService service) {
        this.service = service;
    }

    @GetMapping
    public List<YouTubeLiveStream> getAllLiveStreams() {
        return service.getAllLiveStreams();
    }
    @PostMapping
    public YouTubeLiveStream createLiveStream(
            @RequestBody CreateLiveStreamRequest request,
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient) {

        String accessToken = authorizedClient
                .getAccessToken()
                .getTokenValue();

        return service.createYouTubeLiveStream(
                accessToken,
                request
        );
    }

    @GetMapping("/{broadcastId}")
    public YouTubeLiveStream getLiveStream(
            @PathVariable String broadcastId) {
        return service.getLiveStreamByBroadcastId(broadcastId);
    }
}
