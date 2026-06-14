package om.example.xmljsonservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.xmljsonservice.exception.InvalidXmlException;
import com.example.xmljsonservice.service.XmlService;
import com.example.xmljsonservice.util.XmlValidationUtil;


@ExtendWith(MockitoExtension.class)
public class XmlServiceTest {
	
	@Mock
	XmlValidationUtil xmlValidationUtil;
	
	@InjectMocks
	private XmlService xmlService;
	
	@Test
	void shouldConvertValidXmlToJson() throws Exception {

	    String xml = """
	        <Employee>
	            <name>Ram</name>
	            <age>25</age>
	        </Employee>
	        """;

	    Map<String, Object> result =
	            xmlService.convertXmlToJson(xml);

	    assertNotNull(result);
	    assertEquals("Ram", result.get("name"));
	    assertEquals("25", result.get("age"));
	}
	
	@Test
	void shouldThrowExceptionForInvalidXml() {

	    String invalidXml = """
	        <Employee>
	            <name>Pratik</name>
	            <age>abc</age>
	        </Employee>
	        """;

	    doThrow(new InvalidXmlException("XML Validation Failed"))
	            .when(xmlValidationUtil)
	            .validateXml(anyString());

	    InvalidXmlException exception =
	            assertThrows(
	                    InvalidXmlException.class,
	                    () -> xmlService.convertXmlToJson(invalidXml)
	            );

	    assertEquals(
	            "XML Validation Failed",
	            exception.getMessage());
	}

}
