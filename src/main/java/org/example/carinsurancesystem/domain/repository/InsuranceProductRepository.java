package org.example.carinsurancesystem.domain.repository;

import org.example.carinsurancesystem.domain.entity.InsuranceProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsuranceProductRepository extends JpaRepository<InsuranceProduct, String> {

}