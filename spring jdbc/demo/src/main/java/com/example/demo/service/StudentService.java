
package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repo.Studenrepo;

@Service
public class StudentService {
    @Autowired
    private Studenrepo repo;
    public Studenrepo getrepo() {
        return repo;
    }
    public void setrepo(Studenrepo repo) {
        this.repo=repo;
    }
    public void saveStudentToRepo(Student s) {
        repo.save(s);
    }
    public List<Student> getall() {
        // TODO Auto-generated method stub
        return repo.findall();
    }
    
}
