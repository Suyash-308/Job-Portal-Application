package com.jobportal.jobportalapplication.controller;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.service.JobSeekerService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/jobseeker")
public class JobSeekerController {

    private JobSeekerService jobSeekerService;

    @GetMapping("/jobs")
    public ResponseEntity<List<JobDto>> getAllJobs() {
        List<JobDto> jobDto=jobSeekerService.getAllJobs();
        return ResponseEntity.ok(jobDto);
    }

    @GetMapping("/jobs/{id}")
    public ResponseEntity<JobDto> getJobById(@PathVariable int id) {
        return ResponseEntity.ok(jobSeekerService.getJobById(id));
    }
}
