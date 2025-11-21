package com.jobportal.jobportalapplication.service;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.entity.Job;
import com.jobportal.jobportalapplication.exception.ResourceNotFoundException;
import com.jobportal.jobportalapplication.repository.JobRepository;
import com.jobportal.jobportalapplication.util.JobMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@Service
@AllArgsConstructor
@Transactional
public class JobSeekerServiceImp implements JobSeekerService {
    private JobRepository jobRepository;

    @Override
    public List<JobDto> getAllJobs() {
        List<Job> jonEntity= jobRepository.findAll();
        return jonEntity.stream().map(JobMapper::getJobDto).collect(Collectors.toList());
    }

    @Override
    public JobDto getJobById(int id) {
        Job jobEntity= jobRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee does not exist"));
        return JobMapper.getJobDto(jobEntity) ;
    }
}
