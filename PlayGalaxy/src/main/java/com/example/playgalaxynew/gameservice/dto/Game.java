package com.example.playgalaxynew.gameservice.dto;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="games")
public class Game {
    @Id
    int gameId;
    String gameName;
    String desc;
    int ratings;
    int capacity;
    double price;
    String fileKey;
    String fileName;
    long fileSize;
    public Game()
    {

    }


    public Game(int gameId, String gameName, String desc, int ratings, int capacity, double price, String fileKey, String fileName, long fileSize) {
        this.gameId = gameId;
        this.gameName = gameName;
        this.desc = desc;
        this.ratings = ratings;
        this.capacity = capacity;
        this.price = price;
        this.fileKey = fileKey;
        this.fileName = fileName;
        this.fileSize = fileSize;
    }


    public int getGameId() {
        return gameId;
    }

    public void setGameId(int gameId) {
        this.gameId = gameId;
    }

    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public int getRatings() {
        return ratings;
    }

    public void setRatings(int ratings) {
        this.ratings = ratings;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public double getPrice() {
        return price;
    }

    public String getFileKey() {
        return fileKey;
    }

    public String getFileName() {
        return fileName;
    }

    public long getFileSize() {
        return fileSize;
    }

}
