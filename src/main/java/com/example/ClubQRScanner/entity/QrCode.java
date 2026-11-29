package com.example.ClubQRScanner.entity;
import jakarta.persistence.*;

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

    public QrCode(User user, UUID code){
        this.user = user;
        this.code = code;
    }
    protected QrCode() {
    }

    public void setUsed(boolean used) {
        this.used = used;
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

    public boolean isUsed() {
        return used;
    }
}
