package com.psb.phoneshopV1.page;

import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface BrandPage {
	int DEFAULT_PAGE_NUMBER = 1;
	int DEFAULT_PAGE_LITMIT = 2;
	String pageNumber = "_page";
	String pageLimit = "_limit";
	
	static Pageable pageUtil(int pageNum, int pageLimit){
		if(pageNum < DEFAULT_PAGE_NUMBER) {
			pageNum = DEFAULT_PAGE_NUMBER;
		}
		if(pageLimit < 1) {
			pageLimit = DEFAULT_PAGE_LITMIT;
		}
		return PageRequest.of(pageNum - 1, pageLimit);
	}
	
	static Pageable pageFilter(Map<String, String> param) {
		int pageNum = DEFAULT_PAGE_NUMBER;
		int pageLim = DEFAULT_PAGE_LITMIT;
		if(param.containsKey(pageNumber)) {
			pageNum = Integer.parseInt(param.get(pageNumber));
		}
		if(param.containsKey(pageLimit)) {
			pageLim = Integer.parseInt(param.get(pageLimit));
		}
		return pageUtil(pageNum, pageLim);
	}
}
