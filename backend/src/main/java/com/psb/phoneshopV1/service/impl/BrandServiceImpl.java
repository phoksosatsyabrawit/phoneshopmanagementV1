package com.psb.phoneshopV1.service.impl;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.exception.ResourceNotFoundException;
import com.psb.phoneshopV1.page.BrandPage;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.BrandService;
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
	public Page<Brand> gets(Map<String, String> param) {
		Specification<Brand> brandspec = new BrandSpec(BrandSpec.specFilter(param));
		Pageable page = BrandPage.pageFilter(param);
		return brandRepository.findAll(brandspec, page);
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
