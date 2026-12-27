package com.psb.phoneshopV1.service;

import java.util.List;
import java.util.Map;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand get(Integer id);
	List<Brand> gets(Map<String, String> param);
	Brand update(Integer id, BrandDTO dto);
	void delete(Integer id);
}
