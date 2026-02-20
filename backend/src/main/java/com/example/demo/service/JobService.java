package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Job;
import com.example.demo.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepo;

    // ✅ Add Job
    public Job addJob(Job job) {
        return jobRepo.save(job);
    }

    // ✅ Get All Jobs
    public List<Job> getAllJobs() {
        return jobRepo.findAll();
    }

    // ✅ Delete Job by ID
    public void deleteJob(Long id) {
        jobRepo.deleteById(id);
    }
}
