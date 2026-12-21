package com.example.playgalaxynew.gameservice.service;

import com.example.playgalaxynew.gameservice.dto.Library;
import com.example.playgalaxynew.gameservice.repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibraryService {
    @Autowired
    LibraryRepository libraryRepository;

    public void addMylib(Library library)
    {
        libraryRepository.save(library);
    }

    public List<Library> getmylib()
    {
        return libraryRepository.findAll();
    }

     public void removelib(Library library)
     {
         libraryRepository.deleteById(library.getLib_id());
     }

    }
