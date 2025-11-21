package com.jobportal.jobportalapplication.service;

import com.jobportal.jobportalapplication.dto.JobDto;

import java.util.List;

public interface JobSeekerService {
      List <JobDto>getAllJobs();
      JobDto  getJobById(int id);
}
