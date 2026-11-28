package com.zidio.repository;

import com.zidio.entity.Technician;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {
    boolean existsByEmpCode(String empCode);
    boolean existsByEmail(String email);
}
