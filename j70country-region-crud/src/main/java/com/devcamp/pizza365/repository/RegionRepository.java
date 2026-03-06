package com.devcamp.pizza365.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devcamp.pizza365.model.CRegion;

@Repository
public interface RegionRepository extends JpaRepository<CRegion, Long> {
    // Tìm danh sách vùng theo mã vùng
    List<CRegion> findByRegionCode(String regionCode);

    // Tìm danh sách vùng theo tên vùng
    List<CRegion> findByRegionName(String regionName);

    // Tìm vùng thuộc một quốc gia cụ thể (dựa vào mã quốc gia)
    List<CRegion> findByCountryCountryCode(String countryCode);

    // Tìm vùng thuộc một quốc gia cụ thể (dựa vào tên quốc gia)
    List<CRegion> findByCountryCountryName(String countryName);
    // Thêm dòng này để hết gạch đỏ ở Controller
    List<CRegion> findByCountryId(Long countryId);
    
    // Tiện thể thêm luôn hàm count để phục vụ subTask 7
    long countByCountryId(Long countryId);
}

