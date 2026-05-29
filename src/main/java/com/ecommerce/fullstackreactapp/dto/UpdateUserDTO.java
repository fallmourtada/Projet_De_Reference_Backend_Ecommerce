package com.ecommerce.fullstackreactapp.dto;


import lombok.Data;

@Data
public class UpdateUserDTO {
    private String email;

    private String username;

    private String name;
}
