package com.devcamp.pizza365.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devcamp.pizza365.model.Drink;
import com.devcamp.pizza365.repository.DrinkRepository;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class DrinkController {
    @Autowired
    private DrinkRepository drinkRepository; // Bạn tạo interface tương tự Voucher nhé

    @GetMapping("/drinks")
    public ResponseEntity<List<Drink>> getAllDrinks() {
        return new ResponseEntity<>(drinkRepository.findAll(), HttpStatus.OK);
    }
}
