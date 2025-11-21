package com.jobportal.jobportalapplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Builder
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="job_id")
    private int id;

    @Column(name="job_name")
    private String jobName;

    @Column(name="job_discription")
    private String description;

    @Column(name="job_company_name")
    private String companyName;

    @Column(name="job_company_mail")
    private String companyEmail;

    @Column(name="location")
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name="employee_type")
    private EmployeeType employeeType;

    @Enumerated(EnumType.STRING)
    @Column(name="experience_level")
    private ExperienceLevel experienceLevel;

    @Column(name="salary")
    private double salary;

    @ManyToOne
    @JoinColumn(name = "posted_by")
    private User postedBy;

    @Column(name="job_created_time")
    private LocalDateTime createdAt;

    @Column(name="job_updated_time")
    private LocalDateTime updatedAt;


}
