package org.example.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.example.model.base.BaseEntity;

@Entity
@Getter
@Setter
public class Lessons extends BaseEntity {
    private String lessonName;
    @Column(columnDefinition = "text")
    private String lessonExplanation;
    @Column(columnDefinition = "text")
    private String lessonConfirmTest;

    @ManyToOne
    private Course course;
}
