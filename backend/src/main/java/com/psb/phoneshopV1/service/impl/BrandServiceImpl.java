package com.psb.phoneshopV1.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.exception.ResourceNotFoundException;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.BrandService;
import com.psb.phoneshopV1.specification.BrandFilter;
import com.psb.phoneshopV1.specification.BrandSpec;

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
	public List<Brand> gets(Map<String, String> param) {
		BrandFilter brandFilter = new BrandFilter();
		if(param.containsKey("id")) {
			String id = param.get("id");
			brandFilter.setId(Integer.parseInt(id));
		}
		if(param.containsKey("name")) {
			String name = param.get("name");
			brandFilter.setName(name);
		}
		Specification<Brand> brandspec = new BrandSpec(brandFilter);
		return brandRepository.findAll(brandspec);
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
