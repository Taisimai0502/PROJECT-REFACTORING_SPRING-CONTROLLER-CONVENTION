package com.devcamp.pizza365.repository;

import com.devcamp.pizza365.model.CCountry;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CountryRepository extends JpaRepository<CCountry, Long> {
    // SubTask 1
    CCountry findByCountryCode(String code);

    // SubTask 2
    CCountry findByCountryName(String name);

    // SubTask 3: Tìm Country dựa trên mã vùng (Region Code) của nó
    CCountry findByRegionsRegionCode(String regionCode);

    // SubTask 4: Tìm Country dựa trên tên vùng (Region Name) của nó
    CCountry findByRegionsRegionName(String regionName);
}
