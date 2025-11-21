package com.jobportal.jobportalapplication.util;

import com.jobportal.jobportalapplication.dto.UserDto;
import com.jobportal.jobportalapplication.entity.Role;
import com.jobportal.jobportalapplication.entity.User;

public class UserMapper {
    public static User getUser(UserDto userDto) {
        return User.builder().id(userDto.getId()).name(userDto.getName()).email(userDto.getEmail()).password(userDto.getPassword()).role(userDto.getRole()).build();
    }

    public static UserDto getUserDto(User user) {
        return UserDto.builder().id(user.getId()).name(user.getName()).email(user.getEmail()).password(user.getPassword()).role(user.getRole()).build();
    }
}
