package org.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.example.model.base.BaseEntity;

@Entity
@Getter
@Setter
public class Course extends BaseEntity {
    private String name;
    @Column(columnDefinition = "text")
    private String roadmap;
    private String description;
    private Double price;
}
