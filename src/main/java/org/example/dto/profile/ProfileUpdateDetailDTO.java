package org.example.dto.profile;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProfileUpdateDetailDTO {
    @NotNull(message = "name required")
    private String fullName;
}
