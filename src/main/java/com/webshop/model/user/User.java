package com.webshop.model.user;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The {@code User} class represents a user in the system.
 * It contains information about the user's credentials and role.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    /**
     * The unique identifier for the user.
     */
    private int id;

    /**
     * The username of the user, used for authentication.
     */
    private String username;

    /**
     * The hashed password of the user for secure storage.
     */
    private String passwordHash;

    /**
     * The role assigned to the user, defining their permissions.
     */
    private UserRole userRole;
}
