package com.jobportal.jobportalapplication.controller;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.service.EmployerService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/employer")
public class EmployerController {
    private EmployerService employerService;

    @PostMapping("/jobs")
    ResponseEntity<JobDto> createJob(@RequestBody JobDto jobDto) {
        JobDto savedJob=employerService.create(jobDto);
        return ResponseEntity.created(URI.create("/api/employer/jobs/"+savedJob.getId())).body(savedJob);
    }

    @GetMapping("/jobs/{id}")
    ResponseEntity<JobDto> getJobById(@PathVariable int id){
        JobDto savedJob=employerService.getJobById(id);
        return ResponseEntity.ok(savedJob);
    }

    @GetMapping("/jobs")
    ResponseEntity<List<JobDto>> getAllJob(){
        List<JobDto> savedJob=employerService.getAllJob();
        return ResponseEntity.ok(savedJob);
    }
}
