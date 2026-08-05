package com.example.demo.repo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Student;

@Repository
public class Studenrepo {
    private JdbcTemplate jdbcTemplate;
    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }
    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Student s) {
        // TODO Auto-generated method stub
        jdbcTemplate.update("INSERT INTO students (roll_no, name, marks) VALUES (?, ?, ?)", s.getRollNo(), s.getName(), s.getMarks());
    }

    public List<Student> findall() {
        // TODO Auto-generated method stub
        List<Student> students = new ArrayList<>();
        return students;
    }
    
}
