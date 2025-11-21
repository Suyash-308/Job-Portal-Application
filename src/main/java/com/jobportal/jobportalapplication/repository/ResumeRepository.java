package com.jobportal.jobportalapplication.repository;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume,Integer> {
}
