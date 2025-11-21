package com.jobportal.jobportalapplication.util;

import com.jobportal.jobportalapplication.dto.ApplicationDto;
import com.jobportal.jobportalapplication.entity.Application;

public class ApplicationMapper {
    public static Application getApplication(ApplicationDto applicationDto) {
        return Application.builder().id(applicationDto.getId()).job(applicationDto.getJobId()).user(applicationDto.getUserId()).status(applicationDto.getStatus()).build();
    }

    public static ApplicationDto getApplicationDto(Application application) {
        return ApplicationDto.builder().id(application.getId()).jobId(application.getJob()).userId(application.getUser()).status(application.getStatus()).build();
    }
}
