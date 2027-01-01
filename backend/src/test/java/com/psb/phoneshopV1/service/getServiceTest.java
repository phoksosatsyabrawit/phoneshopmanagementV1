package com.psb.phoneshopV1.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.psb.phoneshopV1.entity.Brand;
import com.psb.phoneshopV1.exception.ResourceNotFoundException;
import com.psb.phoneshopV1.repository.BrandRepository;
import com.psb.phoneshopV1.service.impl.BrandServiceImpl;

@ExtendWith(MockitoExtension.class)
public class getServiceTest {

	@Mock
	private BrandRepository brandRepository;
	
	@InjectMocks
	private BrandServiceImpl brandServiceImpl;
	
	@Test
	public void brandGetTest() {
		//given
		Brand brand = new Brand();
		brand.setId(1);
		brand.setName("apple");
		//when
		when(brandRepository.findById(1)).thenReturn(Optional.of(brand));
		Brand getBrand = brandServiceImpl.get(1);
		//then
		assertEquals(1, getBrand.getId());
		assertEquals("apple", getBrand.getName());
	}
	
	@Test
	public void brandGetThrowExceptionTest() {
		//given
		//when
		when(brandRepository.findById(2)).thenReturn(Optional.empty());
		//then
		assertThatThrownBy(() -> brandServiceImpl.get(2))
			.isInstanceOf(ResourceNotFoundException.class).hasMessage("%s with id %d not found.", "Brand", 2);
		
	}
}
