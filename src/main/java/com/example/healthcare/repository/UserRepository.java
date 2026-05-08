package com.example.healthcare.repository;

import com.example.healthcare.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    // Thêm dòng này để lấy danh sách Bác sĩ
    java.util.List<com.example.healthcare.model.entity.User> findByRole(com.example.healthcare.model.entity.Role role);
}