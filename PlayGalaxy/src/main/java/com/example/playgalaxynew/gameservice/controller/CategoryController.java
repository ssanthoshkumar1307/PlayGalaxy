package com.example.playgalaxynew.gameservice.controller;

import com.example.playgalaxynew.gameservice.dto.Category;
import com.example.playgalaxynew.gameservice.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    CategoryService c1;
    @GetMapping("/getallcategory")
    public List<Category> getCategory()
    {
        return c1.getcategory();
    }

    @PostMapping("/addCategory")
    public String addcategory(@RequestBody Category category)
    {
        c1.addcategory(category);
        return "Category Added Successfully";
    }

    @DeleteMapping("/deletecategory")
    public String remcategory(@RequestBody Category category)
    {
        c1.removecategory(category);
        return "Category Removed Successfully";
    }
}
