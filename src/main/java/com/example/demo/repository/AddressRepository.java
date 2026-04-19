package com.example.demo.repository;

import com.example.demo.entity.User;
import com.example.demo.entity.UserAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<UserAddress,Long> {
    List<UserAddress> findByUserId(Long userId);
    Optional<UserAddress> findByIdAndUserId(Long id ,Long  UserId);
}
