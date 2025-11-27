package com.finansee.controller;

import com.finansee.service.CategoryService;
import com.finansee.dto.CategoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired private CategoryService categoryService;

    // Endpoint: GET /api/categories?type=EXPENSE
    @GetMapping
    public List<CategoryDTO> getCategories(@RequestParam String type) {
        return categoryService.getCategoriesByType(type);
    }
}