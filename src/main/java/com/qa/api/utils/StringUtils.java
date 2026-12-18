package com.qa.api.utils;

import com.github.javafaker.Faker;

public class StringUtils {
	
	public static String createName() {
		Faker faker = new Faker();

		String name = faker.name().fullName();
		return name;
	}

}
