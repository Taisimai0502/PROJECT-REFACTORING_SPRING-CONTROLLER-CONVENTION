package com.devcamp.pizza365.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devcamp.pizza365.model.CCountry;
import com.devcamp.pizza365.repository.CountryRepository;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class CountryController {

    @Autowired
    private CountryRepository countryRepository;

    // 1. Get ALL Countries (Refactoring getAllCountry)
    @GetMapping("/countries")
    public ResponseEntity<List<CCountry>> getAllCountry() {
        try {
            List<CCountry> countries = countryRepository.findAll();
            return new ResponseEntity<>(countries, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 2. Create Country (Refactoring createCountry)
    @PostMapping("/countries")
    public ResponseEntity<CCountry> createCountry(@RequestBody CCountry pCountry) {
        try {
            CCountry savedCountry = countryRepository.save(pCountry);
            return new ResponseEntity<>(savedCountry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 3. Update Country (Refactoring updateCountry)
    @PutMapping("/countries/{id}")
    public ResponseEntity<CCountry> updateCountry(@PathVariable("id") Long id, @RequestBody CCountry pCountry) {
        try {
            Optional<CCountry> countryData = countryRepository.findById(id);
            if (countryData.isPresent()) {
                CCountry _country = countryData.get();
                _country.setCountryCode(pCountry.getCountryCode());
                _country.setCountryName(pCountry.getCountryName());
                // Lưu ý: Cập nhật các trường khác của CCountry nếu có tại đây
                return new ResponseEntity<>(countryRepository.save(_country), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 4. Delete Country (Refactoring deleteCountryById)
    @DeleteMapping("/countries/{id}")
    public ResponseEntity<Object> deleteCountryById(@PathVariable("id") Long id) {
        try {
            countryRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 5. Count Countries (Refactoring countCountry)
    @GetMapping("/countries/count")
    public ResponseEntity<Long> countCountry() {
        try {
            long count = countryRepository.count();
            return new ResponseEntity<>(count, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 6. Check Country Exist (Refactoring checkCountryById)
    @GetMapping("/countries/check/{id}")
    public ResponseEntity<Boolean> checkCountryById(@PathVariable("id") Long id) {
        try {
            boolean exists = countryRepository.existsById(id);
            return new ResponseEntity<>(exists, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 7. Get All Countries with Pagination (Phân trang)
    @GetMapping("/countries/page")
    public ResponseEntity<Page<CCountry>> getAllCountriesPaged(Pageable pageable) {
        try {
            Page<CCountry> countriesPage = countryRepository.findAll(pageable);
            return new ResponseEntity<>(countriesPage, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}