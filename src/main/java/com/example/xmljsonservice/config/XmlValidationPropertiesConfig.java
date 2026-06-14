package com.example.xmljsonservice.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

@Component
@ConfigurationProperties(prefix = "xml.validation")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class XmlValidationPropertiesConfig {

	String xsdPath;
	
	public void setXsdPath(String xsdPath) {
		this.xsdPath=xsdPath;
	}
	
	public String getxsdPath() {
		return xsdPath;
	}
}
