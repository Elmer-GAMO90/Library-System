package com.sistemaBiblioteca.users.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserDTO {

    private Integer id;
    private String username;
    private String password;
    private String email;
    private Set<String> roles;
}
