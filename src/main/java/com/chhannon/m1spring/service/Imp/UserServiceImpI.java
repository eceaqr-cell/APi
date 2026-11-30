package com.chhannon.m1spring.service.Imp;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.dto.UserUpdateRequest;
import com.chhannon.m1spring.mapper.UserMapper;
import com.chhannon.m1spring.model.User;
import com.chhannon.m1spring.repository.UserRepository;
import com.chhannon.m1spring.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static java.util.Arrays.stream;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpI implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
            .orElseThrow(()-> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found!"
            ));
        log.info("Before mapping:{}", user);
        userMapper.mapUserUpdateRequestToUser(userUpdateRequest, user);
        log.info("After mapping:{}", user);
        userRepository.save(user);
        return userMapper.mapUserToUserResponse(user);
    }

    /**
     * @param id
     */
    @Override
    public void deleteById(UUID id) {

    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
//        user.setFullName(userCreateRequest.fullName());
//        user.setUsername(userCreateRequest.username());
//        user.setPassword(userCreateRequest.password());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);
        log.info("After saving user: {}", savedUser.getId());

        return userMapper.mapUserToUserResponse(savedUser);
//                .id(savedUser.getId())
//                .fullName(savedUser.getFullName())
//                .isActive(savedUser.getIsActive())
//                .build();
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
//                .map(user -> UserResponse.builder()
//                        .id(user.getId())
//                        .fullName(user.getFullName())
//                        .isActive(user.getIsActive())
//                        .build())
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found!"
                ));
    }

}

