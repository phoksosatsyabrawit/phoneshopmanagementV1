package com.psb.phoneshopV1.service;

import java.util.Map;

import org.springframework.data.domain.Page;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand get(Integer id);
	Page<Brand> gets(Map<String, String> param);
	Brand update(Integer id, BrandDTO dto);
	void delete(Integer id);
}
