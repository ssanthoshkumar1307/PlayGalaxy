
package com.communityandengagement.gameservice.client;

import com.communityandengagement.gameservice.grpc.GameRequest;
import com.communityandengagement.gameservice.grpc.GameResponse;
import com.communityandengagement.gameservice.grpc.GameServiceGrpc;

import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class GameServiceGrpcClient {

    private final GameServiceGrpc.GameServiceBlockingStub gameStub;

    public GameServiceGrpcClient(
            GameServiceGrpc.GameServiceBlockingStub gameStub) {
        this.gameStub = gameStub;
    }

    public boolean checkGameExists(int gameId) {

        GameRequest request = GameRequest.newBuilder()
                .setGameId(gameId)
                .build();

        GameResponse response = gameStub
                .withDeadlineAfter(3, TimeUnit.SECONDS)
                .checkGameExists(request);

        return response.getExists();
    }
}
