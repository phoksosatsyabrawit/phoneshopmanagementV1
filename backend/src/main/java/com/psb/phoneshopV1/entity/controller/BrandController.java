package com.psb.phoneshopV1.entity.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.service.BrandService;
import com.psb.phoneshopV1.service.util.BrandMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("brands")
@RequiredArgsConstructor
public class BrandController {

	
	private final BrandService brandService;

	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody BrandDTO brandDto) { 
		Brand brand = BrandMapper.toBrand(brandDto);
		return ResponseEntity.ok(brandService.create(brand));
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> get(@PathVariable("id") Integer brandId){
		Brand brand = brandService.get(brandId);
		return ResponseEntity.ok(BrandMapper.toBrandDto(brand));
	}
	
	@GetMapping
	public ResponseEntity<?> gets(){
		List<Brand> brands = brandService.gets();
		return ResponseEntity.ok(brands);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO dto){
		Brand updated = brandService.update(brandId, dto);
		return ResponseEntity.ok(BrandMapper.toBrandDto(updated));
	}
}
