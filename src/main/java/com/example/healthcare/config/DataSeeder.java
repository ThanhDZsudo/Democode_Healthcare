package com.example.healthcare.config;

import com.example.healthcare.model.entity.Specialty;
import com.example.healthcare.repository.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final SpecialtyRepository specialtyRepository;

    @Override
    public void run(String... args) throws Exception {
        // Kiểm tra xem bảng specialties đã có dữ liệu chưa, chưa có thì mới bơm vào
        if (specialtyRepository.count() == 0) {
            Specialty s1 = new Specialty();
            s1.setName("Nội tổng quát");
            s1.setDescription("Khám và điều trị các bệnh lý nội khoa chung.");

            Specialty s2 = new Specialty();
            s2.setName("Nhi khoa");
            s2.setDescription("Khám, điều trị bệnh và tư vấn dinh dưỡng cho trẻ em.");

            Specialty s3 = new Specialty();
            s3.setName("Tai Mũi Họng");
            s3.setDescription("Khám và điều trị các bệnh lý về tai, mũi, họng.");

            Specialty s4 = new Specialty();
            s4.setName("Răng Hàm Mặt");
            s4.setDescription("Tư vấn, khám và điều trị các bệnh lý về răng miệng.");

            Specialty s5 = new Specialty();
            s5.setName("Da liễu");
            s5.setDescription("Khám và điều trị các bệnh lý về da.");

            // Lưu toàn bộ vào Database
            specialtyRepository.saveAll(Arrays.asList(s1, s2, s3, s4, s5));
        }
    }
}