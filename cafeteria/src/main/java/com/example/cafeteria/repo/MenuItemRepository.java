package com.example.cafeteria.repo;

import com.example.cafeteria.domain.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    boolean existsByNameIgnoreCase(String name);
}
