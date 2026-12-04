package com.example.ClubQRScanner.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "qr_codes")
public class QrCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "code", nullable = false, unique = true)
    private UUID code;

    @Column(name = "used", nullable = false)
    private boolean used;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    public QrCode(User user, UUID code){
        this.user = user;
        this.code = code;
    }
    protected QrCode() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public void setUsed(boolean used) {
        this.used = used;

        if (used) {
            this.usedAt = LocalDateTime.now();
        } else {
            this.usedAt = null;
        }
    }

    public void setCode(UUID code) {
        this.code = code;
    }

    public User getUser() {
        return user;
    }

    public UUID getCode() {
        return code;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public boolean isUsed() {
        return used;
    }
}
