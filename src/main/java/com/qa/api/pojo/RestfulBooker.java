package com.qa.api.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RestfulBooker {

//	{
//	    "firstname" : "James",
//	    "lastname" : "Brown",
//	    "totalprice" : 111,
//	    "depositpaid" : true,
//	    "bookingdates" : {
//	        "checkin" : "2018-01-01",
//	        "checkout" : "2019-01-01"
//	    },
//	    "additionalneeds" : "Breakfast"
//	}
//	
	private String firstname;
	private String lastname;
	private double totalprice;
	private boolean depositpaid;
	private BookingDates bookingdates;
	private String additionalneeds;
	
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class BookingDates {
		private String checkin;
		private String checkout;
		
	}
	
	
	
	
}
