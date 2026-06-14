package com.example.xmljsonservice.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class XmlIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldConvertXmlToJsonSuccessfully() throws Exception {

        String xml = """
                <Employee>
                    <name>Pratik</name>
                    <age>25</age>
                </Employee>
                """;

        mockMvc.perform(
                post("/api/dynamic_E")
                        .contentType(MediaType.APPLICATION_XML)
                        .content(xml))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Pratik"));
    }
}