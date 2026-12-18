package com.psb.phoneshopV1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.psb.phoneshopV1.entity.Brand;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Integer> {

}
