package com.example.healthcare.controller.patient;

import com.example.healthcare.model.dto.AppointmentRequestDTO;
import com.example.healthcare.model.entity.Role;
import com.example.healthcare.model.entity.User;
import com.example.healthcare.repository.AppointmentRepository;
import com.example.healthcare.repository.SpecialtyRepository;
import com.example.healthcare.repository.UserRepository;
import com.example.healthcare.service.AppointmentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/patient")
@RequiredArgsConstructor
public class PatientController {
    private final AppointmentService appointmentService;
    private final SpecialtyRepository specialtyRepo;
    private final UserRepository userRepo;
    private final AppointmentRepository appointmentRepo;

    @GetMapping("/book-appointment")
    public String showBookForm(Model model) {
        model.addAttribute("specialties", specialtyRepo.findAll());
        model.addAttribute("doctors", userRepo.findByRole(Role.DOCTOR));
        model.addAttribute("dto", new AppointmentRequestDTO());
        return "patient/book-appointment";
    }

    @PostMapping("/book-appointment")
    public String bookAppointment(@ModelAttribute("dto") AppointmentRequestDTO dto,
                                  HttpSession session, Model model) {
        User patient = (User) session.getAttribute("loggedInUser");

        // Validate cơ bản tại Backend
        if (dto.getDate() != null && dto.getDate().isBefore(LocalDate.now())) {
            model.addAttribute("error", "Không thể đặt lịch cho ngày đã qua!");
            prepareData(model);
            return "patient/book-appointment";
        }

        try {
            appointmentService.bookAppointment(patient.getId(), dto.getDoctorId(),
                    dto.getSpecialtyId(), dto.getDate(), dto.getTime());
            return "redirect:/patient/medical-history?success";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage()); // Báo lỗi trùng lịch
            prepareData(model);
            return "patient/book-appointment";
        }
    }

    @GetMapping("/medical-history")
    public String medicalHistory(HttpSession session, Model model) {
        User patient = (User) session.getAttribute("loggedInUser");
        model.addAttribute("appointments", appointmentRepo.findByPatientIdOrderByAppointmentDateDesc(patient.getId()));
        return "patient/medical-history";
    }

    private void prepareData(Model model) {
        model.addAttribute("specialties", specialtyRepo.findAll());
        model.addAttribute("doctors", userRepo.findByRole(Role.DOCTOR));
    }
}