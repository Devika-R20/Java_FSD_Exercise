
package com.usermanagement.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    private String id;
    private String fullName;
    private String email;
    private String phone;
    private String username;
    private String password;
    private String role;
    private boolean active;
}
