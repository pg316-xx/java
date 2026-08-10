package com.example.demo.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Job;

@Repository
public class Jobrepo {

    List<Job> jobs = new ArrayList<>(Arrays.asList(
        new Job(1L, "Software Engineer", "Develops software applications."),
        new Job(2L, "Data Scientist", "Analyzes and interprets complex data."),
        new Job(3L, "Product Manager", "Oversees product development and strategy."),
        new Job(4L, "UX Designer", "Designs user interfaces and experiences."),
        new Job(5L, "DevOps Engineer", "Manages infrastructure and deployment processes."),
        new Job(6L, "QA Engineer", "Tests software for bugs and issues.")
    ));

    public void save(Job job) {
        jobs.add(job);
    }

    public List<Job> findAll() {
        return jobs;
    }

    public Job findById(int id) {
        return jobs.stream()
                .filter(job -> job.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void update(int id, Job updatedJob) {
        
        Job existingJob = findById(id);
        if (existingJob != null) {
            jobs.remove(existingJob);
            jobs.add(updatedJob);
        }
    }
}