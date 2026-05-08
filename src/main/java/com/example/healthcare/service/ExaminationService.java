package com.example.healthcare.service;

public interface ExaminationService {
    void submitExamination(Long appointmentId, String symptoms, String diagnosis, String prescription);
}