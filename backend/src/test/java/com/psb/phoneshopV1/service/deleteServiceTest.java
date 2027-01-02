package com.psb.phoneshopV1.service;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.impl.BrandServiceImpl;

@ExtendWith(MockitoExtension.class)
public class deleteServiceTest {
	
	@Mock
	private BrandRepository brandRepository;
	
	@InjectMocks
	private BrandServiceImpl brandServiceImpl;

	@Test
	public void deleteTest() {
		//given
		Brand brand = new Brand();
		brand.setId(1);
		brand.setName("apple");
		//when
		when(brandRepository.findById(1)).thenReturn(Optional.of(brand));

		brandServiceImpl.delete(1);
		//then
		verify(brandRepository, times(1)).findById(1);
		verify(brandRepository, times(1)).delete(brand);
	}
}
