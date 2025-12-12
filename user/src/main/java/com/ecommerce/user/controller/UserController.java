package com.ecommerce.user.controller;

import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.user.service.UserService;

import java.util.List;

@RestController
@RefreshScope
@RequiredArgsConstructor
//Use either @RequiredArgsConstructor at class level or @Autowired at dependency level
public class UserController {

    @Autowired
    private UserService userService;


    //@GetMapping("/api/users")
    @RequestMapping(value = "/api/users" ,method = RequestMethod.GET)
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        //return userService.fetchAllUsers();
        //Using ResponseEntity & HttpStatus
        //return ResponseEntity.ok(userService.fetchAllUsers());
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<UserResponse> getUsers(@PathVariable Long id) {
        // return userService.fetchUsers(id);
        /*model.User user = userService.fetchUsers(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok();*/
        return userService.fetchUsers(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/api/users")
    public ResponseEntity<String> createUser(@RequestBody UserRequest user) {
        userService.addUser(user);
        return ResponseEntity.ok("User added successfully");
    }
    @PutMapping("/api/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,@RequestBody UserRequest userRequest){
        boolean updatedUser = userService.updateUser(userRequest, id);
        if(updatedUser){
            return ResponseEntity.ok("User updated successfully");
        }return ResponseEntity.notFound().build();

    }
    /*@PostMapping("/api/users")
    public List<model.User> addUser(@RequestBody model.User user) {
        return userService.addUser(user);
    }*/
}
