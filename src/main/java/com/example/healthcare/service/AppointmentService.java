package com.example.healthcare.service;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AppointmentService {
    void bookAppointment(Long patientId, Long doctorId, Long specialtyId, LocalDate date, LocalTime time) throws Exception;
}