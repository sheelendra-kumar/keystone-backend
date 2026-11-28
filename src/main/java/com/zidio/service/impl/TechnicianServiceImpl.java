package com.zidio.service.impl;

import com.zidio.entity.Technician;
import com.zidio.repository.TechnicianRepository;
import com.zidio.service.TechnicianService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class TechnicianServiceImpl implements TechnicianService {
    private final TechnicianRepository technicianRepository;
    public TechnicianServiceImpl(TechnicianRepository technicianRepository) {
        this.technicianRepository = technicianRepository;
    }

    @Override
    public Technician createTechnician(Technician technician) {
        if (technicianRepository.existsByEmpCode(technician.getEmpCode())) {
            throw new RuntimeException("Employee Code already exists");
        }
        if (technicianRepository.existsByEmail(technician.getEmail())) {
            throw new RuntimeException("Employee Email already exists");
        }

        technician.setId(null);
        technician.setActive(true);
        technician.oneCreate();

        return technicianRepository.save(technician);
    }

    @Override
    public Technician getTechnicianById(Long id) {
          return technicianRepository.findById(id).orElseThrow(()->new RuntimeException("Technician not found with ID : "+id));
    }

    @Override
    public List<Technician> AllTechnician() {
        return technicianRepository.findAll();
    }

    @Override
    public Technician updateTechnician(Long id, Technician request) {
        Technician existing  = technicianRepository.findById(id).orElseThrow(()->new RuntimeException("Technician not found with ID: " + id));

       if(!existing.getEmpCode().equals(request.getEmpCode()) && technicianRepository.existsByEmpCode(request.getEmpCode())){
           throw new RuntimeException("Employee Code already exists");
       }
       if(existing.getEmail().equals(request.getEmail()) && technicianRepository.existsByEmail(request.getEmail())){
           throw new RuntimeException("Employee Email already exists ");
       }

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhone(request.getPhone());
        existing.setSpecialization(request.getSpecialization());
        existing.setEmpCode(request.getEmpCode());
        existing.setAvailable(request.getAvailable());
        existing.setCity(request.getCity());
        existing.setState(request.getState());
        existing.setZipCode(request.getZipCode());

        return technicianRepository.save(existing);
    }

    @Override
    public Technician deleteTechnician(Long id) {
     Technician technician = technicianRepository.findById(id).orElseThrow(()->new RuntimeException("Technician not found with ID : "+id));

     technicianRepository.delete(technician);

     return technician;
    }

}
