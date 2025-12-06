package org.example.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.model.base.BaseEntity;

import java.util.Set;

@Entity
@Getter
@Setter
public class Lessons extends BaseEntity {
    private String lessonName;
    @Column(columnDefinition = "text")
    private String lessonExplanation;
    @Column(columnDefinition = "text")
    private String lessonConfirmTest;
    private String videoLink;
    @ManyToOne
    private Course course;
}
