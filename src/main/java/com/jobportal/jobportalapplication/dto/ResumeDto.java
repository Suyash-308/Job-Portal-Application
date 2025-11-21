package com.jobportal.jobportalapplication.dto;

import com.jobportal.jobportalapplication.entity.Job;
import com.jobportal.jobportalapplication.entity.User;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ResumeDto {
    private int id;
    private User userId;
    private Job jobId;
    private String resumeUrl;
}
