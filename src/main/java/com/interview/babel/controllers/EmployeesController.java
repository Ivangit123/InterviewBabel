package com.interview.babel.controllers;

import com.interview.babel.models.Employer;
import com.interview.babel.service.EmployerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("employees")
@AllArgsConstructor
@Validated
public class EmployeesController {

    private final EmployerService employerService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(employerService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return ResponseEntity.ok(employerService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> saveEmployer(@Valid @RequestBody List<Employer> lista){
        return new ResponseEntity<>(employerService.saveEmployees(lista), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployer(@PathVariable Long id,@Valid @RequestBody Employer emp){
        return ResponseEntity.ok(employerService.udpateEmployer(id,emp));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployer(@PathVariable Long id){
        employerService.deleteEmployer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employer>> searchEmployees(@RequestParam String name) {
        List<Employer> result = employerService.getByName(name);
        return ResponseEntity.ok(result);
    }


}
