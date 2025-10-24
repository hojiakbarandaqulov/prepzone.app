
package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.enums.EmailType;
import org.example.model.base.BaseEntity;

@Getter
@Setter
@Entity
public class EmailHistory extends BaseEntity {
    private String code;

    private String email;

    @Enumerated(EnumType.STRING)
    private EmailType emailType;

    private Integer attemptCount;
}
