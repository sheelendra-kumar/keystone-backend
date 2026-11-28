package com.zidio.service;

import com.zidio.entity.Technician;

import java.util.List;

public interface TechnicianService {
    Technician createTechnician(Technician technician);
    Technician getTechnicianById(Long id);
    List<Technician> AllTechnician();
    Technician updateTechnician(Long id, Technician technician);
    Technician deleteTechnician(Long id);
}
