package com.chhannon.m1spring.controller;
import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.dto.UserUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PatchMapping({"{id}"})
    public UserResponse updateById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest userUpdateRequest){
        return userService.updateById(id, userUpdateRequest);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponse create(@RequestBody UserCreateRequest userCreateRequest){
        //    @RequestBody for convert JSON to JAVA object

        return userService.create(userCreateRequest);
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        userService.deleteById(id);
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable UUID id) {
        return userService.getById(id);
    }
}
