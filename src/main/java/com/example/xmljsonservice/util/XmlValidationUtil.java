package com.example.xmljsonservice.util;

import com.example.xmljsonservice.config.XmlValidationPropertiesConfig;
import com.example.xmljsonservice.exception.InvalidXmlException;

import org.springframework.stereotype.Component;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;

import java.io.File;
import java.io.StringReader;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ClassPathResource;

@Component
public class XmlValidationUtil {

	private final XmlValidationPropertiesConfig propertiesConfig;
	
	public XmlValidationUtil(XmlValidationPropertiesConfig propertiesConfig) {
		this.propertiesConfig=propertiesConfig;
	}
	
    public void validateXml(String xmlData) {

        try {

        	//A normal File object may not find it because it's no longer a physical file on disk. after creating the jar 
        	
//        	File xsdFile = new File(
//        	        "src/main/resources/" + propertiesConfig.getxsdPath());
        	
        	//loads it directly from the application's classpath, whether it's: Running in STS,JAR Docker, Kubernetes
        	Resource resource =
                    new ClassPathResource(
                            propertiesConfig.getxsdPath());

        	SchemaFactory schemaFactory =
        	        SchemaFactory.newInstance(
        	                XMLConstants.W3C_XML_SCHEMA_NS_URI);

        	Schema schema =
        	        schemaFactory.newSchema(resource.getURL());

            Validator validator =
                    schema.newValidator();

            validator.validate(
                    new StreamSource(
                            new StringReader(xmlData)));

        } catch (Exception ex) {

            throw new InvalidXmlException(
                    "XML validation failed: "
                            + ex.getMessage());
        }
    }
}