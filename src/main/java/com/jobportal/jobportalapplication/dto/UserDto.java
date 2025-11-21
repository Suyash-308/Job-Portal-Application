package com.jobportal.jobportalapplication.dto;

import com.jobportal.jobportalapplication.entity.Role;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class UserDto {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String password;
    private Role role;
}
