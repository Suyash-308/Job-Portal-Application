package com.jobportal.jobportalapplication.service;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.dto.UserDto;
import com.jobportal.jobportalapplication.entity.Job;
import com.jobportal.jobportalapplication.entity.User;
import com.jobportal.jobportalapplication.exception.ResourceNotFoundException;
import com.jobportal.jobportalapplication.repository.JobRepository;
import com.jobportal.jobportalapplication.util.JobMapper;
import com.jobportal.jobportalapplication.util.UserMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;
@AllArgsConstructor
@Service
@Transactional
public class AdminServiceImp implements AdminService{
    private JobRepository jobRepository;
    @Override
    public JobDto createJob(JobDto jobDto) {
        Job entity = JobMapper.getJob(jobDto);
        Job jobSaved= jobRepository.save(entity);
        return JobMapper.getJobDto(jobSaved);
    }

    @Override
    public void deleteJob(int id) {
        if(!jobRepository.existsById(id)){
            throw new ResourceNotFoundException("Job not found");
        }
        jobRepository.deleteById(id);
    }

    @Override
    public List<JobDto> getAllJobs() {
        List<Job> jobs = jobRepository.findAll();
        return jobs.stream().map(JobMapper::getJobDto).collect(Collectors.toList());
    }

    @Override
    public UserDto getUser(int id) {
        User user = jobRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("user not exist")).getPostedBy();
        return UserMapper.getUserDto(user);
    }

    @Override
    public void deleteUserById(int id) {
        if(!jobRepository.existsById(id)){
            throw new ResourceNotFoundException("user not exist");
        }
        jobRepository.deleteById(id);
    }
}
