package com.my.pharmacy_back.repository;

import com.my.pharmacy_back.entity.PharmacyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacyRepository extends JpaRepository
        <PharmacyEntity, Long> {
    // 쿼리 메서드(placeId 가 중복 됐느지 확인하는 메서드/기능 만들기)
    boolean existsByPlaceId(String placeId);
}
