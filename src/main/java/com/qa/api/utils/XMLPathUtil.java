package com.qa.api.utils;

import java.util.List;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class XMLPathUtil {

	public static <T> List<T> readList(Response response,String xmlString) {
		
String respBody = response.getBody().asString();
		
		XmlPath xmlPath = new XmlPath(respBody);
		
		return  xmlPath.getList(xmlString);
		
	}
	
	public static <T>T read(Response response,String xmlString) {
		
		String respBody = response.getBody().asString();
				
				XmlPath xmlPath = new XmlPath(respBody);
				
				xmlPath.get(xmlString);
				
				return  xmlPath.get(xmlString);
				
			}
	
}
