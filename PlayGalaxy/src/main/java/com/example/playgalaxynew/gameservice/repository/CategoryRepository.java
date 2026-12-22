package com.example.playgalaxynew.gameservice.repository;

import com.example.playgalaxynew.gameservice.dto.Category;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface CategoryRepository extends MongoRepository<Category, Integer> {
}