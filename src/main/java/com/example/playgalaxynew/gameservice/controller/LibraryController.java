package com.example.playgalaxynew.gameservice.controller;

import com.example.playgalaxynew.gameservice.dto.Library;
import com.example.playgalaxynew.gameservice.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class LibraryController {
    @Autowired
    LibraryService libraryService;

    @PostMapping("/addmylibrary")
    public String addlib(@RequestBody Library library)
    {
        libraryService.addMylib(library);
        return "Game added to library";
    }

    @GetMapping("/getmylibrary")
    public List<Library> getlib()
    {
        return libraryService.getmylib();
    }

    @DeleteMapping("/deletelib")
    public String dellib(@RequestBody Library lib)
    {
        libraryService.removelib(lib);
        return "Game Removed form My Library!!!";
    }

}
