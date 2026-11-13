package com.josepereira.inventory_admin_suite.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UserResponseDTO {

    private Long id;
    private String fullName;
    private String email;
    private LocalDateTime createAt;
    private Set<String> roles;
}
