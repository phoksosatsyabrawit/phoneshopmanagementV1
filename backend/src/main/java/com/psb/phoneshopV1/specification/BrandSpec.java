package com.psb.phoneshopV1.specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import com.psb.phoneshopV1.entity.Brand;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.Data;

@SuppressWarnings("serial")
@Data
public class BrandSpec implements Specification<Brand> {
	private final BrandFilter brandFilter;
	List<Predicate> predicates = new ArrayList<>();

	@Override
	public @Nullable Predicate toPredicate(Root<Brand> brand, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
		if(brandFilter.getId() != null) {
			Predicate id = brand.get("id").in(brandFilter.getId());
			predicates.add(id);
		}
		if(brandFilter.getName() != null) {
			Predicate name = criteriaBuilder.like(brand.get("name"), "%" + brandFilter.getName().toLowerCase() + "%");
			predicates.add(name);
		}
		return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
	}
	
	public static BrandFilter specFilter(Map<String, String> param){
		BrandFilter brandFilter = new BrandFilter();
		if(param.containsKey("id")) {
			String id = param.get("id");
			brandFilter.setId(Integer.parseInt(id));
		}
		if(param.containsKey("name")) {
			String name = param.get("name");
			brandFilter.setName(name);
		}
		return brandFilter;
	}
}
