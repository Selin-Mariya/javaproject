package com.jobplatform.service;

import com.jobplatform.entity.Job;
import com.jobplatform.entity.User;
import com.jobplatform.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public List<Job> getOpenJobs() {
        return jobRepository.findOpenJobs();
    }

    public Optional<Job> getJobById(Long id) {
        return jobRepository.findById(id);
    }

    public List<Job> getJobsByEmployer(User employer) {
        return jobRepository.findByEmployer(employer);
    }

    public List<Job> getJobsByEmployee(User employee) {
        return jobRepository.findByEmployee(employee);
    }

    public Job assignJobToEmployee(Long jobId, User employee) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        if (job.getStatus() != Job.JobStatus.OPEN) {
            throw new RuntimeException("Job is not available");
        }
        
        job.setEmployee(employee);
        job.setStatus(Job.JobStatus.TAKEN);
        return jobRepository.save(job);
    }

    public Job updateJobStatus(Long jobId, Job.JobStatus status) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        job.setStatus(status);
        return jobRepository.save(job);
    }
}
