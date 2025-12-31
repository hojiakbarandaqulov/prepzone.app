package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.GeneralStatus;
import org.example.enums.Role;
import org.example.model.base.BaseEntity;

@Getter
@Setter
@Entity
public class Profile extends BaseEntity {
    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    @Enumerated(EnumType.STRING)
    private GeneralStatus status;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne
    private Attach photo;

}
