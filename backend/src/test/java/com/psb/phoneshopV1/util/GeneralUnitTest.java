package com.psb.phoneshopV1.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class GeneralUnitTest {

	@Test
	public void stringToIntergerTest(){
		//given
		List<String> lists = List.of("linus", "jame", "gate");
		//when
		List<Integer> stringToInterger = GeneralUnit.stringToInterger(lists);
		//then
		assertEquals(3, stringToInterger.size());
		assertEquals(5, stringToInterger.get(0));
	}
	
	@Test
	public void getEvenElementTest() {
		//given
		List<Integer> numbers = List.of(4, 5, 7, 8, 12, 14, 17, 20);
		//when
		List<Integer> evenElement = GeneralUnit.getEvenElement(numbers);
		//then
		assertEquals(5, evenElement.size());
		assertEquals(4, evenElement.get(0));
		assertEquals(8, evenElement.get(1));
	}
}
