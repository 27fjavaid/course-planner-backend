package com.fatima.courseplanner.repository;

import com.fatima.courseplanner.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
