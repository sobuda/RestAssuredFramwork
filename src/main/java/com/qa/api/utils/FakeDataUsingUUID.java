package com.qa.api.utils;

import java.util.UUID;

public class FakeDataUsingUUID {

	private static String uniqueId = UUID.randomUUID().toString().substring(0, 8);

	public static String fakeName() {
		String randomName = "User " + uniqueId; // e.g., "User a1b2c3d4"

		return randomName;// e.g., "user_a1b2c3d4@example.com"

	}

	public static String fakeEmail() {

		String randomEmail = "user_" + uniqueId + "@example.com";

		return randomEmail;// e.g., "user_a1b2c3d4@example.com"

	}

}
