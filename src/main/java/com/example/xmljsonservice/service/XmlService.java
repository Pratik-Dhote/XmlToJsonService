package com.example.xmljsonservice.service;

import com.example.xmljsonservice.util.XmlJsonUtil;
import com.example.xmljsonservice.util.XmlValidationUtil;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@Slf4j
public class XmlService {
	
	@Autowired
	XmlValidationUtil xmlValidationUtil;

    public Map<String, Object> convertXmlToJson(String xmlData) throws Exception {

    	 log.info("Received XML Request");
    	 
    	 xmlValidationUtil.validateXml(xmlData);
    	 
         Map<String, Object> response =
                 XmlJsonUtil.convertXmlToMap(xmlData);

         log.info("XML successfully converted");

         return response;
    }
}