package com.example.playgalaxynew.gameservice.grpc;

import com.example.playgalaxynew.gameservice.repository.GameRepository;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class GameGrpcService extends GameServiceGrpc.GameServiceImplBase {

    private final GameRepository gameRepository;

    public GameGrpcService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public void checkGameExists(
            GameRequest request,
            StreamObserver<GameResponse> responseObserver) {

        int gameId = request.getGameId();

        boolean exists = gameRepository.existsById(gameId);

        GameResponse response = GameResponse.newBuilder()
                .setExists(exists)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}