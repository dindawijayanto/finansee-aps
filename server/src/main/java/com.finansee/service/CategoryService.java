package com.finansee.service;

import com.finansee.dto.CategoryDTO;
import com.finansee.entity.Category;
import com.finansee.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CategoryService {
    @Autowired private CategoryRepository categoryRepository;

    public List<CategoryDTO> getCategories(UUID accountId, String type) {
        // Mengambil kategori milik akun spesifik + filter tipe
        List<Category> categories = categoryRepository.findByAccountIdAndType(accountId, type.toUpperCase());

        // Jika user belum punya kategori custom, bisa load kategori default (opsional logic)
        // if (categories.isEmpty()) { ... load defaults ... }

        return categories.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private CategoryDTO convertToDto(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setType(category.getType());
        dto.setIconUrl(category.getIcon());
        return dto;
    }
}