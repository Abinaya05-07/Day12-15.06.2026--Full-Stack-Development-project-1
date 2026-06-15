//Student<->Courses(One-to-Many)

package com.example.fullstackproject1;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="courses")
@Data
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="course_id")
    private Long id;
    @Column(name="course_name",nullable = false)
    private String name;
    @ManyToOne
    @JoinColumn(name="student_id",referencedColumnName = "student_id")
    private Student student; //many courses belong to one student
}
