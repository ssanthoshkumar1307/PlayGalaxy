package com.example.playgalaxynew.gameservice.service;

import com.example.playgalaxynew.gameservice.dto.Category;
import com.example.playgalaxynew.gameservice.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository categoryRepository;
    public List<Category> getcategory() {
        return categoryRepository.findAll();
    }

    public void addcategory(Category category)
    {
        categoryRepository.save(category);
    }

    public void removecategory(Category category)
    {
        categoryRepository.deleteById(category.getCat_id());
    }
}
