package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Job;
import com.example.demo.services.Jobservice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
public class Jobrest {
    @Autowired
    private Jobservice jobService;
    @GetMapping("jobposts")
    public List<Job> allJobs() {
        return jobService.getAllJobs();
    }
    @GetMapping("jobposts/{id}")
    public Job getJobById(@PathVariable int id) {
        return jobService.getJobById(id);
    }
    @PostMapping("jobposts")
    public List<Job> postJob(@RequestBody Job job) {
       
        jobService.addJob(job);
        return jobService.getAllJobs();
    }
    @PutMapping("jobposts/{id}")
    public String putJob(@PathVariable int id, @RequestBody Job job) {
        //TODO: process PUT request
        jobService.updateJob(id, job);
        return "Job updated successfully";
    }
    


    
}
