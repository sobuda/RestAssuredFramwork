package com.qa.api.utils;

import java.time.LocalDate;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;

public class RandomTestDataUtil {

	public static String getRandomAdultBirthday(int minAge, int maxAge) {
		LocalDate today = LocalDate.now();
		long minDay = today.minusYears(maxAge).toEpochDay();
		long maxDay = today.minusYears(minAge).toEpochDay();

		long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay + 1);
		return LocalDate.ofEpochDay(randomDay).toString(); // e.g., "1998-04-12"
	}

	public static String getRandomBirthday() {
		long minDay = LocalDate.of(1970, 1, 1).toEpochDay();
		long maxDay = LocalDate.of(2005, 12, 31).toEpochDay();

		long randomDay = ThreadLocalRandom.current().nextLong(minDay, maxDay + 1);
		LocalDate randomBirthday = LocalDate.ofEpochDay(randomDay);

		// Default ISO format: "1994-08-23" (standard for REST APIs)
		return randomBirthday.toString();
	}

//	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//	String formattedDate = randomBirthday.format(formatter); // e.g., "23/08/1994"

	public static String getRandomTenDigitPhone() {
		int firstDigit = ThreadLocalRandom.current().nextInt(6, 10); // 6, 7, 8, or 9
		long remainingNine = ThreadLocalRandom.current().nextLong(100000000L, 1000000000L);
		return firstDigit + String.valueOf(remainingNine); // e.g., "8492017462"
	}
	
	
	private static final String[] ISO_COUNTRIES = Locale.getISOCountries();

    // Returns full country name (e.g., "Ireland", "Canada", "Japan")
    public static String getRandomCountryName() {
        String code = ISO_COUNTRIES[ThreadLocalRandom.current().nextInt(ISO_COUNTRIES.length)];
        return new Locale.Builder().setRegion(code).build().getDisplayCountry(Locale.ENGLISH);
    }

    // Returns 2-letter ISO code (e.g., "IE", "CA", "JP")
    public static String getRandomCountryCode() {
        return ISO_COUNTRIES[ThreadLocalRandom.current().nextInt(ISO_COUNTRIES.length)];
    }
    
    public static String getRandomSupportedCountry() {
        String[] countries = {"Ireland", "United Kingdom", "Germany", "France", "Spain", "Netherlands", "United States", "Canada"};
        return countries[ThreadLocalRandom.current().nextInt(countries.length)];
    }
    
    public static String getRandomNonZeroFiveDigitCode() {
        int code = ThreadLocalRandom.current().nextInt(10000, 100000);
        return String.valueOf(code); // e.g., "48291"
    }
    
    private static final String[] IRISH_CITIES = {
            "Dublin", "Cork", "Limerick", "Galway", "Waterford", 
            "Newbridge", "Naas", "Drogheda", "Swords", "Kilkenny"
        };

        // Option B: Major global cities
        private static final String[] GLOBAL_CITIES = {
            "Dublin", "London", "New York", "Toronto", "Berlin", 
            "Paris", "Sydney", "Tokyo", "Amsterdam", "Singapore"
        };

        public static String getRandomCity() {
            return IRISH_CITIES[ThreadLocalRandom.current().nextInt(IRISH_CITIES.length)];
        }
        
        private static final String[] FIRST_NAMES = {
                "Priya", "Aarav", "Rohan", "Ananya", "Vikram", "Neha", "Kabir", "Meera",
                "Liam", "Aoife", "Conor", "Saoirse", "Cian", "Niamh", "Oisin", "Ciara"
            };

            private static final String[] LAST_NAMES = {
                "Sharma", "Patel", "Nair", "Kulkarni", "Reddy", "Verma", "Joshi", "Menon",
                "Murphy", "Kelly", "Byrne", "Ryan", "Walsh", "O'Connor", "Doyle", "McCarthy"
            };

            public static String getRandomFirstName() {
                return FIRST_NAMES[ThreadLocalRandom.current().nextInt(FIRST_NAMES.length)];
            }

            public static String getRandomLastName() {
                return LAST_NAMES[ThreadLocalRandom.current().nextInt(LAST_NAMES.length)];
            }

            public static String getRandomFullName() {
                return getRandomFirstName() + " " + getRandomLastName();
            }
    
    
}


