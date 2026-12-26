package com.example.playgalaxynew.gameservice.repository;

import com.example.playgalaxynew.gameservice.dto.Game;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface GameRepository extends MongoRepository<Game, String> {

    boolean existsByGameId(String gameId);

    Optional<Game> findByGameId(String gameId);
}