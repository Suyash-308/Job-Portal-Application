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
public class EmployerServiceImp implements EmployerService {
    private JobRepository jobRepository;
    @Override
    public JobDto create(JobDto jobDto) {
        Job entity= JobMapper.getJob(jobDto);
        Job savedJob=jobRepository.save(entity);
        return JobMapper.getJobDto(savedJob);
    }

    @Override
    public JobDto getJobById(int id) {
        Job entity= jobRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Job not found"));
        return  JobMapper.getJobDto(entity) ;
    }

    @Override
    public List<JobDto> getAllJob() {
        List<Job> jobs=jobRepository.findAll();
        return jobs.stream().map(JobMapper::getJobDto).collect(Collectors.toList());
    }
}
