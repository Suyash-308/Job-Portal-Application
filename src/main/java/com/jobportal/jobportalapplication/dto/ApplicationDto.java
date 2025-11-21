package com.jobportal.jobportalapplication.dto;

import com.jobportal.jobportalapplication.entity.Job;
import com.jobportal.jobportalapplication.entity.Status;
import com.jobportal.jobportalapplication.entity.User;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ApplicationDto {
    private int id;
    private Job jobId;
    private User userId;
    private Status status;
}
