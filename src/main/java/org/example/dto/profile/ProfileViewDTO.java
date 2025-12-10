package org.example.dto.profile;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.GeneralStatus;
import org.example.enums.Role;

@Getter
@Setter
public class ProfileViewDTO {
    private Long id;
    private String fullName;
    private String email;
    private GeneralStatus status;
    private Role role;
}
