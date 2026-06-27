package com.steverado9.springboot_RESTAPI_best_practices;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public int createUser(UserRequest userRequest) {
        if (userRequest.password.isBlank()) {

        }
        if (userRequest.name.isBlank()) {}

        return 1;
    }
}
