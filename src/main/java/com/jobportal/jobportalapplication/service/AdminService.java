package com.jobportal.jobportalapplication.service;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.dto.UserDto;

import java.util.List;

public interface AdminService {
    JobDto createJob(JobDto jobDto);
    void deleteJob(int id);
    List<JobDto> getAllJobs();
    UserDto getUser(int id);
    void deleteUserById(int id);
}
