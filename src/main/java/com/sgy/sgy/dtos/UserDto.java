package com.sgy.sgy.dtos;

import com.sgy.sgy.entities.Role;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private String id;
    private String name;
    private String email;
    private String password;
    private Role role;
}
