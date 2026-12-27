package com.psb.phoneshopV1.service;

import java.util.List;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand get(Integer id);
	List<Brand> gets(String name);
	Brand update(Integer id, BrandDTO dto);
	void delete(Integer id);
}
