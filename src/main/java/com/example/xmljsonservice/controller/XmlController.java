package com.example.xmljsonservice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import com.example.xmljsonservice.dto.ApiResponseGeneric;
import com.example.xmljsonservice.dto.EmployeeRequest;
import com.example.xmljsonservice.dto.EmployeeResponse;
import com.example.xmljsonservice.service.XmlService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;


@RestController
@RequestMapping("/api")
public class XmlController {
	
	
	  private final XmlService xmlService;

	    public XmlController(XmlService xmlService) {
	        this.xmlService = xmlService;
	    }
	
	// This for static data handling if we know the fixed data format 
	
	@PostMapping(value = "/convert", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<EmployeeResponse> convertXml(@RequestBody EmployeeRequest request){
		
		EmployeeResponse response= new EmployeeResponse();
		
	response.setEmployeeName(request.getEmployeeName());
	response.setMessage("converted to XML to JSON");
	
	return ResponseEntity.ok(response);
			
	}
	
	// Dynamic data
	
	@PostMapping(value = "/dynamic", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<String> dynamicXmltoJson(@RequestBody String xmlData)throws Exception{
		
		XmlMapper xmlMapper =new XmlMapper();
		
		JsonNode jsonNode=xmlMapper.readTree(xmlData.getBytes());
		
		  ObjectMapper objectMapper = new ObjectMapper();

		    String json = objectMapper
		            .writerWithDefaultPrettyPrinter()
		            .writeValueAsString(jsonNode);
		
		return ResponseEntity.ok(json);
	}
	
	
	
	
	//ENTERPRISE LEVEL CODE FOR CONVERTING XMl TO JSON Dynamically
	@Operation(                            // this for documenting the API for swagger
		    summary = "Convert XML to JSON",
		    description = "Accepts XML and returns JSON"
		)
	@ApiResponses({
        @ApiResponse(
                responseCode = "200",
                description = "XML converted successfully",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                value = """
                                {
                                  "success": true,
                                  "message": "XML converted successfully",
                                  "data": {
                                    "name": "Pratik",
                                    "age": 25
                                  }
                                }
                                """
                        )
                )
        ),
        @ApiResponse(
                responseCode = "400",
                description = "Invalid XML Request",
                content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                                value = """
                                {
                                  "success": false,
                                  "message": "Invalid XML Request",
                                  "data": "Validation Error"
                                }
                                """
                        )
                )
        )
})
	@PostMapping(
	        value = "/dynamic_E",
	        consumes = MediaType.APPLICATION_XML_VALUE,
	        produces = MediaType.APPLICATION_JSON_VALUE
	)
	public ResponseEntity<ApiResponseGeneric<Map<String, Object>>> dynamicXmlToJsonEnterprise(
	        @RequestBody String xmlData) throws Exception {

		// Passing to service for converting xml to json
		Map<String, Object> response =
                xmlService.convertXmlToJson(xmlData);

		// Setting API Response 
		ApiResponseGeneric<Map<String, Object>> apiResponse= new ApiResponseGeneric<>();
		
		apiResponse.setSuccess(true);
		apiResponse.setMessage("XML Processed Successfully");
		apiResponse.setTimestamp(LocalDateTime.now());
		apiResponse.setData(response);
		
		
	    return ResponseEntity.ok(apiResponse);
	}
}
