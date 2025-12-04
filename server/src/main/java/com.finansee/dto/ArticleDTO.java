package com.finansee.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class ArticleDTO {
    private String id; // Atau Long/UUID sesuai Entity
    private String title;
    private String author;
    private String imageUrl;
    private String content; // Bisa dikirim snippet saja jika list
    private Date publishedAt;
}