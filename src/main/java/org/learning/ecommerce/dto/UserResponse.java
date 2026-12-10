package org.learning.ecommerce.dto;

import lombok.Data;
import org.learning.ecommerce.entities.UserRole;


@Data
public class UserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;

    private AddressDTO address;
}
