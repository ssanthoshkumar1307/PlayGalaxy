package com.example.playgalaxynew.gameservice.grpc;

import com.example.playgalaxynew.gameservice.dto.Game;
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

        System.out.println("===== GAME GRPC METHOD CALLED =====");

        String gameId = request.getGameId();

        System.out.println("Received Game ID: " + gameId);

        System.out.println("Total Games: " + gameRepository.count());

        Game game = gameRepository.findByGameId(gameId).orElse(null);

        System.out.println("Game Found: " + (game != null));

        GameResponse.Builder response = GameResponse.newBuilder();

        if (game != null) {

            System.out.println("Game Name: " + game.getGameName());
            System.out.println("Game Price: " + game.getPrice());
            System.out.println("File Key: " + game.getFileKey());

            response.setExists(true)
                    .setPrice(game.getPrice())
                    .setFileKey(game.getFileKey());


        } else {
            response.setExists(false);
        }

        responseObserver.onNext(response.build());
        responseObserver.onCompleted();
    }
}