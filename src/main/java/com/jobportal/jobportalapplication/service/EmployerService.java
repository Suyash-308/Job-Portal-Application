package com.jobportal.jobportalapplication.service;

import com.jobportal.jobportalapplication.dto.JobDto;

import java.util.List;

public interface EmployerService {
    JobDto create(JobDto jobDto);
    JobDto getJobById(int id);
    List<JobDto> getAllJob();
}