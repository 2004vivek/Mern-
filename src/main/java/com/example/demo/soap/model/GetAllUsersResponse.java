package com.example.demo.soap.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "users",
    "message",
    "status"
})
@XmlRootElement(name = "getAllUsersResponse", namespace = "http://example.com/demo/soap")
public class GetAllUsersResponse {
    
    @XmlElement(required = true)
    protected GetAllUsersResponse.Users users = new GetAllUsersResponse.Users();
    
    @XmlElement(required = true)
    protected String message;
    
    @XmlElement(required = true)
    protected String status;

    public GetAllUsersResponse.Users getUsers() {
        return users;
    }

    public void setUsers(GetAllUsersResponse.Users value) {
        this.users = value;
    }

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
    
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "user"
    })
    public static class Users {
        
        @XmlElement(namespace = "http://example.com/demo/soap")
        protected List<UserType> user = new ArrayList<>();

        public List<UserType> getUser() {
            if (user == null) {
                user = new ArrayList<>();
            }
            return this.user;
        }
    }
}

