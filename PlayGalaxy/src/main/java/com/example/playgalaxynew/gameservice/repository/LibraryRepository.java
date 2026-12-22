package com.example.playgalaxynew.gameservice.repository;

import com.example.playgalaxynew.gameservice.dto.Library;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LibraryRepository extends MongoRepository<Library, Integer> {
}