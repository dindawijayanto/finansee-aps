package com.finansee.repository;

import com.finansee.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
    // Ambil notifikasi milik user tertentu, urutkan dari yang terbaru
    List<Notification> findByUserIdOrderByTimestampDesc(UUID userId);

    // Hitung notifikasi yang belum dibaca
    long countByUserIdAndIsReadFalse(UUID userId);
}