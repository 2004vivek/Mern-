package com.example.demo.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * Standalone SOAP Client for Testing
 * Run this class to test SOAP endpoints
 */
public class SoapClient {
    
    private static final String SOAP_ENDPOINT = "http://localhost:8080/ws";
    
    public static void main(String[] args) {
        System.out.println("=== SOAP Client Test ===");
        System.out.println("Make sure the server is running on http://localhost:8080\n");
        
        try {
            // Test Create User
            System.out.println("1. Testing Create User...");
            testCreateUser();
            
            Thread.sleep(1000);
            
            // Test Get All Users
            System.out.println("\n2. Testing Get All Users...");
            testGetAllUsers();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testCreateUser() throws Exception {
        String soapBody = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:demo=\"http://example.com/demo/soap\">\n" +
            "   <soapenv:Header/>\n" +
            "   <soapenv:Body>\n" +
            "      <demo:createUserRequest>\n" +
            "         <demo:user>\n" +
            "            <demo:firstName>John</demo:firstName>\n" +
            "            <demo:lastName>Doe</demo:lastName>\n" +
            "            <demo:email>john.doe@example.com</demo:email>\n" +
            "            <demo:phone>+1234567890</demo:phone>\n" +
            "         </demo:user>\n" +
            "      </demo:createUserRequest>\n" +
            "   </soapenv:Body>\n" +
            "</soapenv:Envelope>";
        
        String response = sendSoapRequest(soapBody);
        System.out.println("Response:\n" + formatXml(response));
    }
    
    private static void testGetAllUsers() throws Exception {
        String soapBody = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:demo=\"http://example.com/demo/soap\">\n" +
            "   <soapenv:Header/>\n" +
            "   <soapenv:Body>\n" +
            "      <demo:getAllUsersRequest/>\n" +
            "   </soapenv:Body>\n" +
            "</soapenv:Envelope>";
        
        String response = sendSoapRequest(soapBody);
        System.out.println("Response:\n" + formatXml(response));
    }
    
    private static String sendSoapRequest(String soapBody) throws Exception {
        URL url = new URL(SOAP_ENDPOINT);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
        connection.setRequestProperty("SOAPAction", "");
        connection.setDoOutput(true);
        
        // Send request
        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = soapBody.getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }
        
        // Read response
        int responseCode = connection.getResponseCode();
        System.out.println("Response Code: " + responseCode);
        
        StringBuilder response = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
        }
        
        connection.disconnect();
        return response.toString();
    }
    
    private static String formatXml(String xml) {
        // Simple XML formatting (basic indentation)
        return xml.replace("><", ">\n<").replace("</", "\n</");
    }
}

