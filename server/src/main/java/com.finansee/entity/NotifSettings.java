package com.finansee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "notif_settings")
@Data
@NoArgsConstructor
public class NotifSettings {

    @Id
    private UUID id; // Shared Key dengan User ID

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private boolean generalNotif;
    private String email;
    private boolean budgetAlert;
}