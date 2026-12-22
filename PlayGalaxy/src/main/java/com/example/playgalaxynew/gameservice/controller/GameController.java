package com.example.playgalaxynew.gameservice.controller;

import com.example.playgalaxynew.gameservice.dto.Game;
import com.example.playgalaxynew.gameservice.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class GameController {
    @Autowired
    GameService g1;
    @GetMapping("/getgameinfo")
    public List<Game> getGame()
    {
        return g1.getGameDetails();
    }

    @PostMapping("/addgame")
    public String endgame(@RequestBody Game game) {
     g1.addGame(game);
     return "Game Added successfully....";
    }

    @DeleteMapping("/removegame")
    public String remgame(@RequestBody Game game)
    {
        g1.removeGame(game);
        return "Game removed Successfully...";
    }
}
