package com.psb.phoneshopV1.service.impl;

import java.util.List;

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
		return brandRepository.findById(id)
				.orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND, "Brand with id: %d not found.".formatted(id)));
	}

	@Override
	public List<Brand> gets() {
		return brandRepository.findAll();
	}

}
