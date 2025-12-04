package com.finansee.repository;

import com.finansee.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID; // Pastikan pakai UUID atau Long sesuai Entity Article Anda

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    // Biasanya artikel bersifat global (tidak perlu filter by User ID)
}