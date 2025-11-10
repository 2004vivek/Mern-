package com.example.demo.soap.endpoint;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.example.demo.soap.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

/**
 * SOAP Endpoint for User CRUD operations
 */
@Endpoint
public class UserEndpoint {
    
    private static final String NAMESPACE_URI = "http://example.com/demo/soap";
    
    private final UserService userService;
    
    @Autowired
    public UserEndpoint(UserService userService) {
        this.userService = userService;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createUserRequest")
    @ResponsePayload
    public CreateUserResponse createUser(@RequestPayload CreateUserRequest request) {
        CreateUserResponse response = new CreateUserResponse();
        
        try {
            if (request == null) {
                throw new IllegalArgumentException("Request is null");
            }
            
            UserType userType = request.getUser();
            if (userType == null) {
                throw new IllegalArgumentException("User element is null in request");
            }
            
            User user = new User();
            user.setFirstName(userType.getFirstName());
            user.setLastName(userType.getLastName());
            user.setEmail(userType.getEmail());
            user.setPhone(userType.getPhone());
            
            User savedUser = userService.createUser(user);
            
            UserType responseUser = new UserType();
            responseUser.setId(savedUser.getId());
            responseUser.setFirstName(savedUser.getFirstName());
            responseUser.setLastName(savedUser.getLastName());
            responseUser.setEmail(savedUser.getEmail());
            responseUser.setPhone(savedUser.getPhone());
            
            response.setUser(responseUser);
            response.setMessage("User created successfully");
            response.setStatus("SUCCESS");
        } catch (Exception e) {
            UserType responseUser = new UserType();
            response.setUser(responseUser);
            response.setMessage("Error creating user: " + e.getMessage());
            response.setStatus("ERROR");
        }
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getUserRequest")
    @ResponsePayload
    public GetUserResponse getUser(@RequestPayload GetUserRequest request) {
        GetUserResponse response = new GetUserResponse();
        
        try {
            java.util.Optional<User> userOptional = userService.getUserById(request.getId());
            
            if (userOptional.isPresent()) {
                User user = userOptional.get();
                UserType responseUser = new UserType();
                responseUser.setId(user.getId());
                responseUser.setFirstName(user.getFirstName());
                responseUser.setLastName(user.getLastName());
                responseUser.setEmail(user.getEmail());
                responseUser.setPhone(user.getPhone());
                
                response.setUser(responseUser);
                response.setMessage("User retrieved successfully");
                response.setStatus("SUCCESS");
            } else {
                UserType responseUser = new UserType();
                response.setUser(responseUser);
                response.setMessage("User not found");
                response.setStatus("NOT_FOUND");
            }
        } catch (Exception e) {
            UserType responseUser = new UserType();
            response.setUser(responseUser);
            response.setMessage("Error retrieving user: " + e.getMessage());
            response.setStatus("ERROR");
        }
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllUsersRequest")
    @ResponsePayload
    public GetAllUsersResponse getAllUsers(@RequestPayload GetAllUsersRequest request) {
        GetAllUsersResponse response = new GetAllUsersResponse();
        
        try {
            List<User> users = userService.getAllUsers();
            
            GetAllUsersResponse.Users usersList = response.getUsers();
            for (User user : users) {
                UserType userType = new UserType();
                userType.setId(user.getId());
                userType.setFirstName(user.getFirstName());
                userType.setLastName(user.getLastName());
                userType.setEmail(user.getEmail());
                userType.setPhone(user.getPhone());
                usersList.getUser().add(userType);
            }
            
            response.setMessage("Users retrieved successfully");
            response.setStatus("SUCCESS");
        } catch (Exception e) {
            response.setMessage("Error retrieving users: " + e.getMessage());
            response.setStatus("ERROR");
        }
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateUserRequest")
    @ResponsePayload
    public UpdateUserResponse updateUser(@RequestPayload UpdateUserRequest request) {
        UpdateUserResponse response = new UpdateUserResponse();
        
        try {
            if (request == null) {
                throw new IllegalArgumentException("Request is null");
            }
            
            // Debug: Log request details
            System.out.println("UpdateUserRequest received: " + (request != null ? "not null" : "null"));
            
            UserType userType = request.getUser();
            System.out.println("UserType from request: " + (userType != null ? "not null" : "null"));
            
            if (userType == null) {
                throw new IllegalArgumentException("User element is null in request. Make sure your SOAP request includes the <user> element with all fields.");
            }
            
            if (userType.getId() == null || userType.getId().isEmpty()) {
                throw new IllegalArgumentException("User ID is required for update");
            }
            
            User user = new User();
            user.setId(userType.getId());
            user.setFirstName(userType.getFirstName());
            user.setLastName(userType.getLastName());
            user.setEmail(userType.getEmail());
            user.setPhone(userType.getPhone());
            
            User updatedUser = userService.updateUser(user);
            
            UserType responseUser = new UserType();
            responseUser.setId(updatedUser.getId());
            responseUser.setFirstName(updatedUser.getFirstName());
            responseUser.setLastName(updatedUser.getLastName());
            responseUser.setEmail(updatedUser.getEmail());
            responseUser.setPhone(updatedUser.getPhone());
            
            response.setUser(responseUser);
            response.setMessage("User updated successfully");
            response.setStatus("SUCCESS");
        } catch (Exception e) {
            UserType responseUser = new UserType();
            response.setUser(responseUser);
            response.setMessage("Error updating user: " + e.getMessage());
            response.setStatus("ERROR");
        }
        
        return response;
    }
    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteUserRequest")
    @ResponsePayload
    public DeleteUserResponse deleteUser(@RequestPayload DeleteUserRequest request) {
        DeleteUserResponse response = new DeleteUserResponse();
        
        try {
            // Add validation to check if request and ID are not null
            if (request == null) {
                throw new IllegalArgumentException("Request is null");
            }
            
            if (request.getId() == null || request.getId().isEmpty()) {
                throw new IllegalArgumentException("User ID is required for deletion");
            }
            
            userService.deleteUser(request.getId());
            response.setMessage("User deleted successfully");
            response.setStatus("SUCCESS");
        } catch (IllegalArgumentException e) {
            response.setMessage("Validation error: " + e.getMessage());
            response.setStatus("ERROR");
        } catch (Exception e) {
            response.setMessage("Error deleting user: " + e.getMessage());
            response.setStatus("ERROR");
        }
        
        return response;
    }
}

