package com.jobportal.jobportalapplication.dto;

import com.jobportal.jobportalapplication.entity.EmployeeType;
import com.jobportal.jobportalapplication.entity.ExperienceLevel;
import com.jobportal.jobportalapplication.entity.User;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class JobDto {
    private int id;
    private String jobName;
    private String description;
    private String companyName;
    private String companyEmail;
    private String location;
    private EmployeeType employeeType;
    private ExperienceLevel experienceLevel;
    private double salary;
    private User postedBy;
}
