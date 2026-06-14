package com.example.xmljsonservice.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.util.Map;

public class XmlJsonUtil {

    private static final XmlMapper xmlMapper = new XmlMapper();

    public static Map<String, Object> convertXmlToMap(
            String xmlData) throws Exception {

    	   String cleanedXml = removeNamespaces(xmlData);

    	    return xmlMapper.readValue(
    	            cleanedXml,
    	            new TypeReference<Map<String, Object>>() {}
        );
    }
    
    // ToCreate Namespace Cleaner, remove namespace form xml if present
    public static String removeNamespaces(String xml) {

        xml = xml.replaceAll("(<\\/?)[a-zA-Z0-9]+:", "$1");

        xml = xml.replaceAll("xmlns(:[a-zA-Z0-9]+)?=\"[^\"]*\"", "");

        return xml;
    }
}