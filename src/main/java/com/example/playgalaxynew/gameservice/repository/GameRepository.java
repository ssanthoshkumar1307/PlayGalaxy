package com.example.playgalaxynew.gameservice.repository;

import com.example.playgalaxynew.gameservice.dto.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GameRepository extends MongoRepository<Game, Integer> {
}