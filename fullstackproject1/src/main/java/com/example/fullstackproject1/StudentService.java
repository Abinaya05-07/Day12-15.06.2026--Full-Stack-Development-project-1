package com.example.fullstackproject1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repo;
    public Student save(Student s){
        if (s.getCourses() != null) {
            for (Course c : s.getCourses()) {
                c.setStudent(s);   // important fix
            }
        }
        return repo.save(s);
    }
    public List<Student> all(){
        return repo.findAll();
    }
}
