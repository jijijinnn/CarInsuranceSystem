package org.example.carinsurancesystem.domain.repository;

import org.example.carinsurancesystem.domain.entity.PremiumRate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional; // 단일 결과 조회를 위해 Optional 사용

@Repository
public interface PremiumRateRepository extends JpaRepository<PremiumRate, Long> {

    List<PremiumRate> findAllByAgeGroupAndCarType(Integer ageGroup, String carType);
}