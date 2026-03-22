package com.local.database.db_explorer.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private Long profileId;
    private String profileFirstName;
    private String profileLastName;
}
