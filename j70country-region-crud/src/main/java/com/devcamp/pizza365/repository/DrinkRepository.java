package com.devcamp.pizza365.repository;

import com.devcamp.pizza365.model.Drink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DrinkRepository extends JpaRepository<Drink, Long> {
    // Phải dùng drinkCode vì class Drink có thuộc tính này
    Optional<Drink> findByDrinkCode(String code);
}