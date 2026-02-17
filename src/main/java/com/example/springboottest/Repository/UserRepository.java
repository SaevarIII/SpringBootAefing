package com.example.springboottest.Repository;
import com.example.springboottest.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User, Long> {
}
