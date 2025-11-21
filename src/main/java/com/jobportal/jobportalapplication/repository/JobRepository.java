package com.jobportal.jobportalapplication.repository;
import com.jobportal.jobportalapplication.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;



public interface JobRepository extends JpaRepository<Job,Integer> {
}
