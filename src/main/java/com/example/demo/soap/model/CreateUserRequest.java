package com.example.demo.soap.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "user"
})
@XmlRootElement(name = "createUserRequest", namespace = "http://example.com/demo/soap")
public class CreateUserRequest {
    
    @XmlElement(name = "user", namespace = "http://example.com/demo/soap", type = UserType.class, required = true)
    protected UserType user;

    public UserType getUser() {
        return user;
    }

    public void setUser(UserType value) {
        this.user = value;
    }
}

