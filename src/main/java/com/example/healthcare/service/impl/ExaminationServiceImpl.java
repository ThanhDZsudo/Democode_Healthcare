package com.example.healthcare.service.impl;

import com.example.healthcare.model.entity.Appointment;
import com.example.healthcare.model.entity.MedicalRecord;
import com.example.healthcare.repository.AppointmentRepository;
import com.example.healthcare.repository.MedicalRecordRepository;
import com.example.healthcare.service.ExaminationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ExaminationServiceImpl implements ExaminationService {
    private final AppointmentRepository appRepo;
    private final MedicalRecordRepository recordRepo;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void submitExamination(Long appointmentId, String symptoms, String diagnosis, String prescription) {
        Appointment app = appRepo.findById(appointmentId).orElseThrow();
        app.setStatus("COMPLETED"); // Khám xong
        appRepo.save(app);

        MedicalRecord record = new MedicalRecord();
        record.setAppointment(app);
        record.setSymptoms(symptoms);
        record.setDiagnosis(diagnosis);
        record.setPrescription(prescription);
        recordRepo.save(record);
    }
}