
package com.communityandengagement.youtube.service;

import com.communityandengagement.youtube.dto.CreateLiveStreamRequest;
import com.communityandengagement.youtube.entity.YouTubeLiveStream;
import com.communityandengagement.youtube.repository.YouTubeLiveStreamRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class YouTubeLiveStreamService {

    private final YouTubeLiveStreamRepository repository;

    public YouTubeLiveStreamService(YouTubeLiveStreamRepository repository) {
        this.repository = repository;
    }

    public YouTubeLiveStream createYouTubeLiveStream(
            String accessToken,
            CreateLiveStreamRequest request) {

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Live stream title is required");
        }

        if (request.getScheduledStartTime() == null ||
                !request.getScheduledStartTime().isAfter(Instant.now())) {
            throw new IllegalArgumentException(
                    "Scheduled start time must be in the future");
        }

        String privacy = request.getPrivacyStatus();

        if (privacy == null ||
                !List.of("private", "unlisted", "public").contains(privacy)) {
            throw new IllegalArgumentException("Invalid privacy status");
        }

        RestClient youtubeClient = RestClient.builder()
                .baseUrl("https://youtube.googleapis.com/youtube/v3")
                .defaultHeader(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + accessToken)
                .build();

        try {
            // STEP 1: Create YouTube broadcast

            Map<String, Object> snippet = new HashMap<>();
            snippet.put("title", request.getTitle());
            snippet.put("scheduledStartTime",
                    request.getScheduledStartTime().toString());

            if (request.getDescription() != null) {
                snippet.put("description", request.getDescription());
            }

            Map<String, Object> status = new HashMap<>();
            status.put("privacyStatus", privacy);

            Map<String, Object> broadcastBody = new HashMap<>();
            broadcastBody.put("snippet", snippet);
            broadcastBody.put("status", status);

            Map<String, Object> broadcastResponse =
                    youtubeClient.post()
                            .uri("/liveBroadcasts?part=snippet,status,contentDetails")
                            .body(broadcastBody)
                            .retrieve()
                            .body(Map.class);

            String broadcastId =
                    (String) broadcastResponse.get("id");


            // STEP 2: Create YouTube live stream

            Map<String, Object> streamSnippet = new HashMap<>();
            streamSnippet.put("title", request.getTitle());

            Map<String, Object> cdn = new HashMap<>();
            cdn.put("ingestionType", "rtmp");
            cdn.put("resolution", "variable");
            cdn.put("frameRate", "variable");

            Map<String, Object> streamBody = new HashMap<>();
            streamBody.put("snippet", streamSnippet);
            streamBody.put("cdn", cdn);

            Map<String, Object> streamResponse =
                    youtubeClient.post()
                            .uri("/liveStreams?part=snippet,cdn,contentDetails")
                            .body(streamBody)
                            .retrieve()
                            .body(Map.class);

            String streamId =
                    (String) streamResponse.get("id");


            // STEP 3: Bind broadcast and stream

            Map<String, Object> bindResponse =
                    youtubeClient.post()
                            .uri(uriBuilder -> uriBuilder
                                    .path("/liveBroadcasts/bind")
                                    .queryParam("id", broadcastId)
                                    .queryParam("streamId", streamId)
                                    .queryParam("part", "id,snippet,status")
                                    .build())
                            .retrieve()
                            .body(Map.class);


            // STEP 4: Save details in MongoDB

            YouTubeLiveStream liveStream = new YouTubeLiveStream();

            liveStream.setBroadcastId(broadcastId);
            liveStream.setStreamId(streamId);
            liveStream.setTitle(request.getTitle());
            liveStream.setDescription(request.getDescription());
            liveStream.setStatus("created");
            liveStream.setWatchUrl(
                    "https://www.youtube.com/watch?v=" + broadcastId);
            liveStream.setScheduledStartTime(
                    request.getScheduledStartTime());
            liveStream.setCreatedAt(Instant.now());

            return repository.save(liveStream);

        } catch (RestClientResponseException ex) {
            throw new RuntimeException(
                    "YouTube API error (" + ex.getStatusCode() + "): "
                            + ex.getResponseBodyAsString(),
                    ex);
        }
    }

    public YouTubeLiveStream saveLiveStream(YouTubeLiveStream liveStream) {
        liveStream.setCreatedAt(Instant.now());
        return repository.save(liveStream);
    }

    public List<YouTubeLiveStream> getAllLiveStreams() {
        return repository.findAll();
    }

    public YouTubeLiveStream getLiveStreamByBroadcastId(String broadcastId) {
        return repository.findByBroadcastId(broadcastId)
                .orElseThrow(() ->
                        new RuntimeException("Live stream not found"));
    }
}
