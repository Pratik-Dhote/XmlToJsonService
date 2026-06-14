package com.example.xmljsonservice;

import org.springframework.boot.SpringApplication;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
	    info = @Info(
	        title = "XML to JSON Converter API",
	        version = "1.0",
	        description = "Microservice to convert XML into JSON",
	        contact = @Contact(
	            name = "Pratik"
	        )
	    )
	)
@SpringBootApplication
public class XmljsonserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(XmljsonserviceApplication.class, args);
	}

}
