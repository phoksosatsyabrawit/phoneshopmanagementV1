package com.psb.phoneshopV1.service.util;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;

public class BrandMapper {
	public static Brand toBrand(BrandDTO dto) {
		Brand brand = new Brand();
		brand.setId(dto.getId());
		brand.setName(dto.getName());
		return brand;
	}
	
	public static BrandDTO toBrandDto(Brand entity) {
		BrandDTO branDto = new BrandDTO();
		branDto.setId(entity.getId());
		branDto.setName(entity.getName());
		return branDto;
	}
}
