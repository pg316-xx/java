package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Job;
import com.example.demo.repository.Jobrepo;

@Service
public class Jobservice {
    @Autowired
    private Jobrepo jobrepo;
    public void addJob(Job job) {
        jobrepo.save(job);    
    }
    public List<Job> getAllJobs() {
        return jobrepo.findAll();
    }
    public Job getJobById(int id) {
        return jobrepo.findById(id);
    }
    public void updateJob(int id, Job updatedJob) {
        jobrepo.update(id, updatedJob);
    }
}
