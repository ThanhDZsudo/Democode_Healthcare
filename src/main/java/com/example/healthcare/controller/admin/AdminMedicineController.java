package com.example.healthcare.controller.admin;

import com.example.healthcare.model.dto.MedicineDTO;
import com.example.healthcare.model.entity.Medicine;
import com.example.healthcare.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/medicines")
@RequiredArgsConstructor
public class AdminMedicineController {
    private final MedicineService medicineService;

    @GetMapping
    public String manageMedicines(Model model) {
        model.addAttribute("medicines", medicineService.getAll());
        model.addAttribute("dto", new MedicineDTO());
        return "admin/medicine-manage";
    }

    @PostMapping("/save")
    public String saveMedicine(MedicineDTO dto) {
        Medicine medicine = new Medicine();
        if (dto.getId() != null) { medicine.setId(dto.getId()); }
        medicine.setName(dto.getName());
        medicine.setUnit(dto.getUnit());
        medicine.setDescription(dto.getDescription());
        medicineService.save(medicine);
        return "redirect:/admin/medicines";
    }

    @GetMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable Long id) {
        medicineService.delete(id);
        return "redirect:/admin/medicines";
    }
}