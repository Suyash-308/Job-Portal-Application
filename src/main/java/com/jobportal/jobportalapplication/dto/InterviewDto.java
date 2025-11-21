package com.jobportal.jobportalapplication.dto;

import com.jobportal.jobportalapplication.entity.Application;
import com.jobportal.jobportalapplication.entity.InterviewStatus;
import com.jobportal.jobportalapplication.entity.User;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class InterviewDto {
    private int id;
    private Application applicationId;
    private User userId;
    private InterviewStatus interviewStatus;
}
