package com.jobportal.jobportalapplication.util;

import com.jobportal.jobportalapplication.dto.InterviewDto;
import com.jobportal.jobportalapplication.entity.Interview;

public class InterviewMapper {
    public static Interview getInterview(InterviewDto interviewDto) {
        return Interview.builder().id(interviewDto.getId()).application(interviewDto.getApplicationId()).user(interviewDto.getUserId()).interviewStatus(interviewDto.getInterviewStatus()).build();
    }

    public static InterviewDto getInterviewDto(Interview interview) {
        return InterviewDto.builder().id(interview.getId()).applicationId(interview.getApplication()).userId(interview.getUser()).interviewStatus(interview.getInterviewStatus()).build();
    }
}
