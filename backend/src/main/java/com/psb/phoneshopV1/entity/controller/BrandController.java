package com.psb.phoneshopV1.entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.service.BrandService;
import com.psb.phoneshopV1.service.util.BrandMapper;

@RestController
@RequestMapping("brands")
public class BrandController {

	@Autowired
	private BrandService brandService;
	
	@PostMapping
	public ResponseEntity<?> save(@RequestBody BrandDTO branDto) {
		Brand brand = BrandMapper.toBrand(branDto);
		brand = brandService.create(brand);
		return ResponseEntity.ok(brand);
	}
}
