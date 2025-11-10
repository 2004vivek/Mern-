package com.example.demo.soap.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "userType", namespace = "http://example.com/demo/soap", propOrder = {
    "id",
    "firstName",
    "lastName",
    "email",
    "phone"
})
public class UserType {
    
    // Default constructor required by JAXB
    public UserType() {
    }
    
    @XmlElement(namespace = "http://example.com/demo/soap", required = false)
    protected String id;
    
    @XmlElement(namespace = "http://example.com/demo/soap", required = true)
    protected String firstName;
    
    @XmlElement(namespace = "http://example.com/demo/soap", required = true)
    protected String lastName;
    
    @XmlElement(namespace = "http://example.com/demo/soap", required = true)
    protected String email;
    
    @XmlElement(namespace = "http://example.com/demo/soap", required = true)
    protected String phone;

    public String getId() {
        return id;
    }

    public void setId(String value) {
        this.id = value;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String value) {
        this.firstName = value;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String value) {
        this.lastName = value;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String value) {
        this.email = value;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String value) {
        this.phone = value;
    }
}

