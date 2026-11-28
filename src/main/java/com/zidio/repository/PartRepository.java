package com.zidio.repository;

import com.zidio.entity.Part;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface  PartRepository extends JpaRepository<Part, Long> {
    Optional<Part> findByPartNumber(String partNumber);
    List<Part> findByActiveTrue();
    List<Part> findByPartNameContainingIgnoreCase(String partName);
}
