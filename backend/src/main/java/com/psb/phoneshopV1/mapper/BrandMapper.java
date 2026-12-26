package com.psb.phoneshopV1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;

@Mapper
public interface BrandMapper {
	BrandMapper INSTNACE = Mappers.getMapper(BrandMapper.class);
	
	Brand toBrand (BrandDTO dto);
	BrandDTO toBrandDto (Brand entity);
}
