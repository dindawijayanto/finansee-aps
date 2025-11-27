package com.finansee.service;

import com.finansee.entity.Category;
import com.finansee.repository.CategoryRepository;
import com.finansee.dto.CategoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    @Autowired private CategoryRepository categoryRepository;

    public List<CategoryDTO> getCategoriesByType(String type) {
        List<Category> categories = categoryRepository.findByType(type.toUpperCase());

        // Mapping Entity ke DTO untuk response
        return categories.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private CategoryDTO convertToDto(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setType(category.getType());
        dto.setIconUrl(category.getIconUrl());
        return dto;
    }
}