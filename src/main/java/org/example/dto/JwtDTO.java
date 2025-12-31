package org.example.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.Role;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JwtDTO {
    private String id;
    private String email;
    private Role role;

    public JwtDTO(String id, String email,Role role) {
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public JwtDTO(String id) {
        this.id = id;
    }

    public JwtDTO(String id, String email) {
        this.id = id;
        this.email = email;
    }
}
