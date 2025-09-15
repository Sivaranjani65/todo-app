package com.example.todo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Task, Integer> {
    List<Task> findByCompleted(boolean completed);
}

