package com.finansee.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @Column(unique = true)
    private String email;

    private String passwordHash;
    private String phone;

    @Temporal(TemporalType.DATE)
    private Date dob; // Date of Birth

    private String pin;

    // Relasi ke Settings
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private NotifSettings notifSettings;

    // Relasi ke Account (Satu user punya banyak akun/dompet)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Account> accounts;
}