package com.qa.api.locationq;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.utils.XMLPathUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class LocationqXMLTest extends BaseTest{

	@Test
	public void locationqTest() {
		
		Map<String, String> pMap = new HashMap<String, String>();
        pMap.put("key",ConfigManager.get("apikey"));
        pMap.put("format","xml");
        pMap.put("statecode","1");
        pMap.put("addressdetails", "0");
        pMap.put("q", "Dublin");
        
        
		Response response = restClient.get(BASE_URL_LOCATIONQ_API, ENDPOINT_LOCATIONQ_API, pMap,null, AuthType.NO_AUTH, ContentType.ANY);
		String xmlString = "searchresults.place.@osm_id='1109531'";
		System.out.println((XMLPathUtil.readList(response, xmlString)));
//		System.out.println((XMLPathUtil.read(response, xmlString)));
		
		
//		List<String> nameList = xmlPath.getList("searchresults.place.@osm_id='264157317'");
		
//		osm_id="264157317"
		
		
	}
}
