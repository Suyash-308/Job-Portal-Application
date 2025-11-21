package com.jobportal.jobportalapplication.util;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.entity.Job;

public class JobMapper {
    public static Job getJob(JobDto jobDto) {
        return Job.builder().id(jobDto.getId()).jobName(jobDto.getJobName()).description(jobDto.getDescription()).companyName(jobDto.getCompanyName()).location(jobDto.getLocation()).employeeType(jobDto.getEmployeeType()).experienceLevel(jobDto.getExperienceLevel()).salary(jobDto.getSalary()).postedBy(jobDto.getPostedBy()).build();
    }
    public static JobDto getJobDto(Job job) {
        return JobDto.builder().id(job.getId()).jobName(job.getJobName()).description(job.getDescription()).companyName(job.getCompanyName()).location(job.getLocation()).employeeType(job.getEmployeeType()).experienceLevel(job.getExperienceLevel()).salary(job.getSalary()).postedBy(job.getPostedBy()).build();
    }
}
