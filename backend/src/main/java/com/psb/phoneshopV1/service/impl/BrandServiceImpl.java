package com.psb.phoneshopV1.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.exception.ResourceNotFoundException;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.BrandService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
	
	 
	private final BrandRepository brandRepository;

	@Override
	public Brand create(Brand brand) { 
		return brandRepository.save(brand);
	}

	@Override
	public Brand get(Integer id) {
		return brandRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Brand", id));
	}

	@Override
	public List<Brand> gets(String name) {
		return brandRepository.findByNameContainingIgnoreCase(name);
	}

	@Override
	public Brand update(Integer id, BrandDTO dto) {
		Brand brand = get(id);
		brand.setName(dto.getName());
		return brandRepository.save(brand);
	}

	@Override
	public void delete(Integer id) {
		Brand brand = get(id);
		brandRepository.delete(brand);
	}

}
