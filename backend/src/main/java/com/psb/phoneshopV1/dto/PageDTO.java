package com.psb.phoneshopV1.dto;

import java.util.List;

import org.springframework.data.domain.Page;

import lombok.Data;

@Data
public class PageDTO {
	private List<?> list;
	private PaginationDTO pagination;
	
	public PageDTO(Page<?> page){
		this.list = page.getContent();
		this.pagination = pagination.builder()
				.pageNumber(page.getPageable().getPageNumber() + 1)
				.pageSize(page.getPageable().getPageSize())
				.totalPage(page.getTotalPages())
				.totalElements(page.getTotalElements())
				.numberOfElements(page.getNumberOfElements())
				.first(page.isFirst())
				.last(page.isLast())
				.empty(page.isEmpty())
				.build();
	}
}
