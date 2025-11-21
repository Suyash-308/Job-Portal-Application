package com.jobportal.jobportalapplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Entity
@Table(name ="Interview")
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name ="interview_id")
    private int id;

    @ManyToOne
    @JoinColumn(name ="application_id")
    private Application application;

    @ManyToOne
    @JoinColumn(name ="user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name ="interview_status")
    private InterviewStatus interviewStatus;

    @Column(name ="interview_shedule_time")
    private LocalDateTime scheduledTime;
}
