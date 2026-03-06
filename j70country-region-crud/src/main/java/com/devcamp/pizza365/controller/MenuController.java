package com.devcamp.pizza365.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devcamp.pizza365.model.Menu;
import com.devcamp.pizza365.repository.MenuRepository;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class MenuController {
    @Autowired
    private MenuRepository menuRepository;

    @GetMapping("/menus")
    public ResponseEntity<List<Menu>> getAllMenus() {
        return new ResponseEntity<>(menuRepository.findAll(), HttpStatus.OK);
    }
}
