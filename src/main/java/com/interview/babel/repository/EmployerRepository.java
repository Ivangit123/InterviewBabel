package com.interview.babel.repository;

import com.interview.babel.models.Employer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployerRepository extends JpaRepository<Employer, Long> {

    List<Employer> findByPrimerNombreContainingIgnoreCase(String primerNombre);

}
