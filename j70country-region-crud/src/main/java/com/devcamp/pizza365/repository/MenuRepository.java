package com.devcamp.pizza365.repository;

import com.devcamp.pizza365.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Đảm bảo có Annotation này
public interface MenuRepository extends JpaRepository<Menu, Long> {
}