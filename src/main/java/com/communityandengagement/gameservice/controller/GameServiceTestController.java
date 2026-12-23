package com.communityandengagement.gameservice.controller;

import com.communityandengagement.gameservice.client.GameServiceGrpcClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameServiceTestController {

    private final GameServiceGrpcClient gameClient;

    public GameServiceTestController(GameServiceGrpcClient gameClient) {
        this.gameClient = gameClient;
    }

    @GetMapping("/check/{gameId}")
    public String checkGame(@PathVariable int gameId) {

        boolean exists = gameClient.checkGameExists(gameId);

        return exists
                ? "Game exists in Game Service"
                : "Game does not exist in Game Service";
    }
}