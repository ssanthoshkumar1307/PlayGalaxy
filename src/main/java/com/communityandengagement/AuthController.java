
package com.communityandengagement;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.client.RestClient;
import java.util.Map;
import com.communityandengagement.youtube.entity.YouTubeChannel;
import com.communityandengagement.youtube.service.YouTubeChannelService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.client.RestClient;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final YouTubeChannelService channelService;

    public AuthController(YouTubeChannelService channelService) {
        this.channelService = channelService;
    }

    @GetMapping("/youtube-channel/save")
    public YouTubeChannel saveYouTubeChannel(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient) {

        String token = authorizedClient.getAccessToken().getTokenValue();

        Map response = RestClient.create()
                .get()
                .uri("https://www.googleapis.com/youtube/v3/channels"
                        + "?part=snippet,statistics&mine=true")
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .body(Map.class);

        List<Map> items = (List<Map>) response.get("items");

        if (items == null || items.isEmpty()) {
            throw new RuntimeException("No YouTube channel found");
        }

        Map channel = items.get(0);
        Map snippet = (Map) channel.get("snippet");
        Map statistics = (Map) channel.get("statistics");
        Map thumbnails = (Map) snippet.get("thumbnails");
        Map defaultThumbnail = (Map) thumbnails.get("default");

        YouTubeChannel youtubeChannel = new YouTubeChannel();

        youtubeChannel.setChannelId((String) channel.get("id"));
        youtubeChannel.setTitle((String) snippet.get("title"));
        youtubeChannel.setDescription((String) snippet.get("description"));
        youtubeChannel.setCustomUrl((String) snippet.get("customUrl"));
        youtubeChannel.setPublishedAt((String) snippet.get("publishedAt"));
        youtubeChannel.setThumbnailUrl((String) defaultThumbnail.get("url"));

        youtubeChannel.setViewCount(
                Long.parseLong((String) statistics.get("viewCount")));
        youtubeChannel.setSubscriberCount(
                Long.parseLong((String) statistics.get("subscriberCount")));
        youtubeChannel.setVideoCount(
                Long.parseLong((String) statistics.get("videoCount")));

        return channelService.saveChannel(youtubeChannel);
    }


    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(Authentication authentication) {

        OAuth2User user = (OAuth2User) authentication.getPrincipal();

        return Map.of(
                "authenticated", authentication.isAuthenticated(),
                "name", user.getAttribute("name"),
                "email", user.getAttribute("email")
        );
    }

    @GetMapping("/youtube-token-status")
    public Map<String, Object> getYouTubeTokenStatus(
            @org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient("google")
            org.springframework.security.oauth2.client.OAuth2AuthorizedClient authorizedClient) {

        var token = authorizedClient.getAccessToken();

        return Map.of(
                "accessTokenAvailable", token != null,
                "youtubeScopeGranted",
                token.getScopes().contains(
                        "https://www.googleapis.com/auth/youtube.force-ssl"
                ),
                "expiresAt", token.getExpiresAt() != null
                        ? token.getExpiresAt().toString()
                        : "Unknown"
        );
    }

    @GetMapping("/youtube-channel")
    public Map<String, Object> getYouTubeChannel(
            @RegisteredOAuth2AuthorizedClient("google")
            OAuth2AuthorizedClient authorizedClient) {

        String accessToken = authorizedClient.getAccessToken().getTokenValue();

        RestClient restClient = RestClient.create();

        Map<?, ?> response = restClient.get()
                .uri("https://www.googleapis.com/youtube/v3/channels"
                        + "?part=snippet,statistics&mine=true")
                .header("Authorization", "Bearer " + accessToken)
                .retrieve()
                .body(Map.class);

        return Map.of("youtubeChannel", response);
    }


}
