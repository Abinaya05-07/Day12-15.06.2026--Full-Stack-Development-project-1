package com.example.fullstackproject1;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Table(name="students") //customize table name
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="student_id") //customize column name
    private Long id;
    @Column(name="student_name",nullable=false,length=100) //customize column name
    private String name;
    @OneToOne(cascade=CascadeType.ALL)
    @JoinColumn(name="profile_id",referencedColumnName = "id")
    private Profile profile;
    @Column(name="student_department") //customize column name
    private String department;
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Course> courses;
}
