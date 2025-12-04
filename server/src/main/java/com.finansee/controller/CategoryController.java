package com.finansee.controller;

import com.finansee.service.CategoryService;
import com.finansee.dto.CategoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired private CategoryService categoryService;

    // GET /api/categories?accountId=...&type=EXPENSE
    @GetMapping
    public List<CategoryDTO> getCategories(
            @RequestParam UUID accountId,
            @RequestParam String type) {
        return categoryService.getCategories(accountId, type);
    }
}