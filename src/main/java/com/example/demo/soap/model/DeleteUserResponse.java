package com.example.demo.soap.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "message",
    "status"
})
@XmlRootElement(name = "deleteUserResponse", namespace = "http://example.com/demo/soap")
public class DeleteUserResponse {
    
    @XmlElement(name = "message", namespace = "http://example.com/demo/soap", required = true)
    protected String message;
    
    @XmlElement(name = "status", namespace = "http://example.com/demo/soap", required = true)
    protected String status;

    public String getMessage() {
        return message;
    }

    public void setMessage(String value) {
        this.message = value;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String value) {
        this.status = value;
    }
}