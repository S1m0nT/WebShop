package com.webshop.model.user;

import lombok.AllArgsConstructor;
import lombok.Data;

enum Role {
    admin, customer, storeman
}

@Data
@AllArgsConstructor
public class User {
    private int id;
    private String username;
    private String passwordHash;
    private Role role;
}
