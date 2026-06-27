package com.steverado9.springboot_RESTAPI_best_practices;

import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//https://localhost:8080/user this is wrong
//https://localhost:8080/user?size=1&page=10&sort pagination url
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @GetMapping
    List<User> getAllUsers(Pageable page) {
        return List.of();
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserRequest user) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
