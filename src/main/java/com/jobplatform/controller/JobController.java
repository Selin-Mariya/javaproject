package com.jobplatform.controller;

import com.jobplatform.dto.ApiResponse;
import com.jobplatform.dto.JobRequest;
import com.jobplatform.entity.Job;
import com.jobplatform.entity.User;
import com.jobplatform.service.JobService;
import com.jobplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllJobs() {
        List<Job> jobs = jobService.getOpenJobs();
        return ResponseEntity.ok(new ApiResponse(true, "Jobs retrieved successfully", jobs));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getJobById(@PathVariable Long id) {
        Optional<Job> job = jobService.getJobById(id);
        if (job.isPresent()) {
            return ResponseEntity.ok(new ApiResponse(true, "Job retrieved successfully", job.get()));
        } else {
            return ResponseEntity.badRequest().body(new ApiResponse(false, "Job not found"));
        }
    }

    @PostMapping
    public ResponseEntity<?> createJob(@Valid @RequestBody JobRequest jobRequest, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            if (user.getRole() != User.Role.EMPLOYER) {
                return ResponseEntity.badRequest().body(new ApiResponse(false, "Only employers can create jobs"));
            }

            Job job = new Job(
                jobRequest.getTitle(),
                jobRequest.getDescription(),
                jobRequest.getPay(),
                jobRequest.getLocation(),
                jobRequest.getCategory(),
                user
            );

            Job createdJob = jobService.createJob(job);
            return ResponseEntity.ok(new ApiResponse(true, "Job created successfully", createdJob));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<?> assignJob(@PathVariable Long id, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            if (user.getRole() != User.Role.EMPLOYEE) {
                return ResponseEntity.badRequest().body(new ApiResponse(false, "Only employees can take jobs"));
            }

            Job job = jobService.assignJobToEmployee(id, user);
            return ResponseEntity.ok(new ApiResponse(true, "Job assigned successfully", job));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserJobs(@PathVariable Long userId, Authentication authentication) {
        try {
            User currentUser = (User) authentication.getPrincipal();
            if (!currentUser.getId().equals(userId) && currentUser.getRole() != User.Role.EMPLOYER) {
                return ResponseEntity.badRequest().body(new ApiResponse(false, "Access denied"));
            }

            User user = userService.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            List<Job> jobs;
            if (user.getRole() == User.Role.EMPLOYER) {
                jobs = jobService.getJobsByEmployer(user);
            } else {
                jobs = jobService.getJobsByEmployee(user);
            }

            return ResponseEntity.ok(new ApiResponse(true, "User jobs retrieved successfully", jobs));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse(false, e.getMessage()));
        }
    }
}
