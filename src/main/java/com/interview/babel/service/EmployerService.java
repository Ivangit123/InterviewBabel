package com.interview.babel.service;

import com.interview.babel.models.Employer;

import java.util.List;

public interface EmployerService {

    List<Employer> getAll();
    Employer getById(Long id);
    List<Employer> saveEmployees(List<Employer> emp);
    Employer udpateEmployer(Long id,Employer emp);
    void deleteEmployer(Long id);
    List<Employer> getByName(String name);

}
