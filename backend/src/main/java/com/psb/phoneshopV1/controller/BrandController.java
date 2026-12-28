package com.psb.phoneshopV1.controller;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.dto.PageDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.mapper.BrandMapper;
import com.psb.phoneshopV1.service.BrandService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("brands")
@RequiredArgsConstructor
public class BrandController {

	
	private final BrandService brandService;
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody BrandDTO brandDto) { 
		Brand brand = BrandMapper.INSTNACE.toBrand(brandDto);
		return ResponseEntity.ok(brandService.create(brand));
	}
	
	@GetMapping("{id}")
	public ResponseEntity<?> get(@PathVariable("id") Integer brandId){
		Brand brand = brandService.get(brandId);
		return ResponseEntity.ok(BrandMapper.INSTNACE.toBrandDto(brand));
	}
	
	@GetMapping
	public ResponseEntity<?> gets(@RequestParam Map<String, String> param){
		Page<Brand> pageBrands = brandService.gets(param);
		PageDTO page = new PageDTO(pageBrands);
		return ResponseEntity.ok(page);	
	}
	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO dto){
		Brand updated = brandService.update(brandId, dto);
		return ResponseEntity.ok(BrandMapper.INSTNACE.toBrandDto(updated));
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Integer brandId){
		brandService.delete(brandId);
		return ResponseEntity.ok(HttpStatus.OK);
	}
}
