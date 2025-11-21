package com.jobportal.jobportalapplication.util;

import com.jobportal.jobportalapplication.dto.ResumeDto;
import com.jobportal.jobportalapplication.entity.Resume;


public class ResumeMapper {
    public static Resume getResume(ResumeDto resumeDto) {
        return Resume.builder().id(resumeDto.getId()).userId(resumeDto.getUserId()).jobId(resumeDto.getJobId()).resumeUrl(resumeDto.getResumeUrl()).build();
    }

    public static ResumeDto getResume(Resume resume) {
        return ResumeDto.builder().id(resume.getId()).userId(resume.getUserId()).jobId(resume.getJobId()).resumeUrl(resume.getResumeUrl()).build();
    }
}
