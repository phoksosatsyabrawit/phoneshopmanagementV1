package com.psb.phoneshopV1.util;

import java.util.List;

public class GeneralUnit {

	public static List<Integer> stringToInterger(List<String> list) {
		return list.stream().map(e -> e.length()).toList();
	}
	
	public static List<Integer> getEvenElement(List<Integer> numbers){
		return numbers.stream().filter(e -> e % 2 == 0).toList();
	}
}
