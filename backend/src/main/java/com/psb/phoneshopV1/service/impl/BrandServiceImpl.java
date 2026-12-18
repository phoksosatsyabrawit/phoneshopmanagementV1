package com.psb.phoneshopV1.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.BrandService;

@Service
public class BrandServiceImpl implements BrandService {
	
	@Autowired 
	private BrandRepository brandRepository;

	@Override
	public Brand create(Brand brand) { 
		return brandRepository.save(brand);
	}

}
