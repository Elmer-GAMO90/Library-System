package com.sistemaBiblioteca.users.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UserRequestDTO {

    private String username;
    private String email;
    private String password;
    private Set<String> roles;
}
