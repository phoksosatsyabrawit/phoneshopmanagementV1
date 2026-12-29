package com.psb.phoneshopV1.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.psb.phoneshopV1.entity.Brand;

@DataJpaTest
public class BrandRepositoryTest {

	@Autowired
	private BrandRepository brandRepository;
	
	@Test
	public void brandRepoTest() {
		//given
		Brand brand = new Brand();
		brand.setName("apple");
		Brand brand1 = new Brand();
		brand1.setName("samsung");
		brandRepository.save(brand);
		brandRepository.save(brand1);
		//when
		List<Brand> filterByName = brandRepository.findByNameContainingIgnoreCase("a");
		//then
		//assertEquals(2, filterByName.size());
		assertEquals("samsung", filterByName.get(1).getName());
		assertEquals(2, filterByName.get(1).getId());
	}
	
}
