package com.jobportal.jobportalapplication.controller;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.dto.UserDto;
import com.jobportal.jobportalapplication.service.AdminService;
import lombok.AllArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/admin")
public class AdminController {
    private AdminService adminService;

    @PostMapping("/jobs")
    ResponseEntity<JobDto> createJob(@RequestBody JobDto jobDto) {
          JobDto savedJob = adminService.createJob(jobDto);
          return  ResponseEntity.created(URI.create("/api/admin/jobs/"+savedJob.getId())).body(savedJob);
    }

    @DeleteMapping("/jobs/{id}")
    ResponseEntity<Void> deleteJob( @PathVariable int id){
         adminService.deleteJob(id);
         return ResponseEntity.ok().build();
    }

    @GetMapping("/jobs")
    ResponseEntity<List<JobDto>> getAllJobs(){
        List<JobDto> jobDto = adminService.getAllJobs();
        return ResponseEntity.ok().body(jobDto);
    }

    @GetMapping("/users/{id}")
    ResponseEntity<UserDto> getUser(@PathVariable int id){
        UserDto userDto = adminService.getUser(id);
        return ResponseEntity.ok().body(userDto);
    }

    @DeleteMapping("/users/{id}")
    ResponseEntity<Void> deleteUserById(@PathVariable int id){
        adminService.deleteUserById(id);
        return ResponseEntity.ok().build();
    }
}