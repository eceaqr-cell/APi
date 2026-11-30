
package com.chhannon.m1spring.mapper;

import com.chhannon.m1spring.dto.UserCreateRequest;
import com.chhannon.m1spring.dto.UserUpdateRequest;
import com.chhannon.m1spring.dto.UserResponse;
import com.chhannon.m1spring.model.User;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void mapUserRequestToUser(
            UserUpdateRequest userUpdateRequest,
            @MappingTarget User user
    );

    void mapUserUpdateRequestToUser(UserUpdateRequest userUpdateRequest, User user);
}
