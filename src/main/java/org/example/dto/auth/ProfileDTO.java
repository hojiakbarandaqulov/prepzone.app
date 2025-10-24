package org.example.dto.auth;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.Role;

@Setter
@Getter
@Data
public class ProfileDTO {
    private String fullName;
    private String email;
    private Role role;
    private String jwt;

}
