package com.example.ClubQRScanner.repository;

import com.example.ClubQRScanner.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {


}
