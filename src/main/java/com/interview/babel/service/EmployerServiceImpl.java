package com.interview.babel.service;

import com.interview.babel.exception.EmployerNotFoundException;
import com.interview.babel.models.Employer;
import com.interview.babel.repository.EmployerRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployerServiceImpl implements EmployerService {


    private final EmployerRepository employerRepository;

    @Override
    public List<Employer> getAll() {
        return employerRepository.findAll();
    }

    @Override
    public Employer getById(Long id) {
        return employerRepository.findById(id).orElseThrow(() -> new EmployerNotFoundException("No se encontro el empleado"));
    }

    @Override
    @Transactional
    public List<Employer> saveEmployees(List<Employer> emp) {
        return employerRepository.saveAll(emp);
    }

    @Override
    @Transactional
    public Employer udpateEmployer(Long id, Employer emp) {
        Employer empFinal = employerRepository.findById(id).orElseThrow(() -> new EmployerNotFoundException("No se encontro el empleado"));
        empFinal.setPrimerNombre(emp.getPrimerNombre());
        empFinal.setSegundoNombre(emp.getSegundoNombre());
        empFinal.setApellidoMaterno(emp.getApellidoMaterno());
        empFinal.setApellidoPaterno(emp.getApellidoPaterno());
        empFinal.setEdad(emp.getEdad());
        empFinal.setSexo(emp.getSexo());
        empFinal.setFechaNacimiento(emp.getFechaNacimiento());
        empFinal.setPuesto(emp.getPuesto());
        empFinal.setStatus(emp.getStatus());
        return employerRepository.save(empFinal);
    }

    @Override
    @Transactional
    public void deleteEmployer(Long id) {
        employerRepository.delete(employerRepository.findById(id).orElseThrow(() -> new EmployerNotFoundException("No se encontro el empleado")));
    }

    @Override
    public List<Employer> getByName(String name) {
        return employerRepository.findByPrimerNombreContainingIgnoreCase(name);
    }
}
