package com.finansee.repository;

import com.finansee.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
    // Cari kategori berdasarkan tipe (INCOME/EXPENSE) DAN Akun pemiliknya
    List<Category> findByAccountIdAndType(UUID accountId, String type);

    // Opsional: Cari kategori default (misal yang accountId-nya null jika ada sistem default category)
    List<Category> findByType(String type);
}