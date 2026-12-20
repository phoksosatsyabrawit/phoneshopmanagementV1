package com.psb.phoneshopV1.service;

import com.psb.phoneshopV1.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand get(Integer id);
}
