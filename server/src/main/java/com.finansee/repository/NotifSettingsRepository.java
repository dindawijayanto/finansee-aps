package com.finansee.repository;

import com.finansee.entity.NotifSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface NotifSettingsRepository extends JpaRepository<NotifSettings, UUID> {
    // Karena ID NotifSettings sama dengan ID User (OneToOne @MapsId),
    // findById sudah cukup untuk mencari settingan user.
}