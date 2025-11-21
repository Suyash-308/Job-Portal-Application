package com.jobportal.jobportalapplication.repository;

import com.jobportal.jobportalapplication.dto.JobDto;
import com.jobportal.jobportalapplication.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application,Integer> {
}
