package com.psb.phoneshopV1.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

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

	@Override
	public Brand get(Integer id) {
		Optional<Brand> brandId = brandRepository.findById(id);
		if(brandId.isPresent()) {
			return brandId.get();
		}
		throw new HttpClientErrorException(HttpStatus.NOT_FOUND, "brands" + id + "not found.");
	}

}
