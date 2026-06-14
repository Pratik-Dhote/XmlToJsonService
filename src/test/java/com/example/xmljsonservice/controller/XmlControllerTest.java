package com.example.xmljsonservice.controller;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.example.xmljsonservice.service.XmlService;


@WebMvcTest(XmlController.class)
public class XmlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private XmlService xmlService;
    
    @Test
    void shouldReturnSuccessResponse() throws Exception {

        Map<String, Object> response =
                new HashMap<>();

        response.put("name", "Pratik");

//        When controller calls service,
//        don't execute real logic,
//        return this fake response.
        when(xmlService.convertXmlToJson(anyString()))
                .thenReturn(response);

        String xml = """
                <Employee>
                    <name>Pratik</name>
                </Employee>
                """;

        mockMvc.perform(
                post("/api/dynamic_E")
                        .contentType(MediaType.APPLICATION_XML)
                        .content(xml))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name")
                        .value("Pratik"));
    }
    
   

}