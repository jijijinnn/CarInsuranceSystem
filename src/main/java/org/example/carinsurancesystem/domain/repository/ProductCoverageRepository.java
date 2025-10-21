package org.example.carinsurancesystem.domain.repository;

import org.example.carinsurancesystem.domain.entity.ProductCoverage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductCoverageRepository extends JpaRepository<ProductCoverage, String> {
}