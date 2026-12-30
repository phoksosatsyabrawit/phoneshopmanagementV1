package com.psb.phoneshopV1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.impl.BrandServiceImpl;

@ExtendWith(MockitoExtension.class)
public class BrandServiceTest {

	@Mock
	private BrandRepository brandRepository;
	
	@InjectMocks
	private BrandServiceImpl brandServiceImpl;
	
	/*
	@BeforeEach
	public void setUp() {
		this.brandService = new BrandServiceImpl(brandRepository);
	}
	*/
	
	@Test
	public void brandServiceTest() {
		//given
		Brand brand = new Brand();
		brand.setId(1);
		brand.setName("apple");
		//when
		when(brandRepository.save(any(Brand.class))).thenReturn(brand);
		Brand brandReturn = brandServiceImpl.create(brand);
		//then
		assertEquals(1, brandReturn.getId());
		assertEquals("apple", brandReturn.getName());
	}
}
