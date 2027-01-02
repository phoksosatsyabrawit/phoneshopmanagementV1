package com.psb.phoneshopV1.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.psb.phoneshopV1.dto.BrandDTO;
import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.impl.BrandServiceImpl;

@ExtendWith(MockitoExtension.class)
public class updateServiceTest {
	
	@Mock
	private BrandRepository brandRepository;
	
	@InjectMocks
	private BrandServiceImpl brandServiceImpl;

	@Test
	public void brandUpdateTest() {
		//given
		BrandDTO dto = new BrandDTO();
		dto.setName("apple v1");
		Brand brand = new Brand();
		brand.setId(1);
		brand.setName("apple");
		
		
		//when
		when(brandRepository.findById(1)).thenReturn(Optional.of(brand));
		when(brandRepository.save(any(Brand.class))).thenAnswer(invocation -> invocation.getArgument(0));
		Brand update = brandServiceImpl.update(1, dto);
		//then
		assertEquals(1, update.getId());
		assertEquals("apple v1", update.getName());
		verify(brandRepository, times(1)).findById(1);
		verify(brandRepository, times(1)).save(brand);
	}
}
