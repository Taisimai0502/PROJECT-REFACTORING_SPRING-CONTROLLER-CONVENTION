package com.devcamp.pizza365.controller;

import com.devcamp.pizza365.model.CRegion;
import com.devcamp.pizza365.model.CCountry;
import com.devcamp.pizza365.repository.RegionRepository;
import com.devcamp.pizza365.repository.CountryRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin
@RequestMapping("/")
public class RegionController {

    @Autowired
    private RegionRepository regionRepository;

    @Autowired
    private CountryRepository countryRepository;

    // 1. Get ALL Regions
    @GetMapping("/regions")
    public ResponseEntity<List<CRegion>> getAllRegions() {
        try {
            return new ResponseEntity<>(regionRepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 2. Get Regions By Country ID (Theo chuẩn /countries/{id}/regions)
    @GetMapping("/countries/{countryId}/regions")
    public ResponseEntity<List<CRegion>> getRegionsByCountryId(@PathVariable Long countryId) {
        try {
            Optional<CCountry> countryData = countryRepository.findById(countryId);
            if (countryData.isPresent()) {
                return new ResponseEntity<>(regionRepository.findByCountryId(countryId), HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 3. Get Region By ID
    @GetMapping("/regions/{id}")
    public ResponseEntity<CRegion> getRegionById(@PathVariable Long id) {
        try {
            Optional<CRegion> regionData = regionRepository.findById(id);
            if (regionData.isPresent()) {
                return new ResponseEntity<>(regionData.get(), HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 4. Create Region (Gán vào một Country cụ thể)
    @PostMapping("/countries/{countryId}/regions")
    public ResponseEntity<CRegion> createRegion(@PathVariable Long countryId, @RequestBody CRegion pRegion) {
        try {
            Optional<CCountry> countryData = countryRepository.findById(countryId);
            if (countryData.isPresent()) {
                pRegion.setCountry(countryData.get()); // Gán quan hệ cha
                CRegion savedRegion = regionRepository.save(pRegion);
                return new ResponseEntity<>(savedRegion, HttpStatus.CREATED);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 5. Update Region
    @PutMapping("/regions/{id}")
    public ResponseEntity<CRegion> updateRegion(@PathVariable Long id, @RequestBody CRegion pRegion) {
        try {
            Optional<CRegion> regionData = regionRepository.findById(id);
            if (regionData.isPresent()) {
                CRegion _region = regionData.get();
                _region.setRegionCode(pRegion.getRegionCode());
                _region.setRegionName(pRegion.getRegionName());
                return new ResponseEntity<>(regionRepository.save(_region), HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 6. Delete Region
    @DeleteMapping("/regions/{id}")
    public ResponseEntity<HttpStatus> deleteRegion(@PathVariable Long id) {
        try {
            regionRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 7. Count Regions By Country ID
    @GetMapping("/countries/{countryId}/regions/count")
    public ResponseEntity<Long> countRegionByCountryId(@PathVariable Long countryId) {
        try {
            long count = regionRepository.countByCountryId(countryId);
            return new ResponseEntity<>(count, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 8. Check Region Exist
    @GetMapping("/regions/check/{id}")
    public ResponseEntity<Boolean> checkRegionById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(regionRepository.existsById(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}