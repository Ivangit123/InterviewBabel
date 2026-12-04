package com.interview.babel.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("employes")
public class EmployesController {

    @GetMapping
    public ResponseEntity<?> GetAll(){
        return null;
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> GetById(@PathVariable Long id){
        return null;
    }
    @PostMapping
    public ResponseEntity<?> SaveEmployer(@RequestBody List<Employer> lista){
        return null;
    }
    @PutMapping("/id")
    public ResponseEntity<?> UpdateEmployer(@PathVariable Long id, @RequestBody Employer emp){
        return null;
    }
    @DeleteMapping("/id")
    public ResponseEntity<?> DeleteEmployer(){
        return null;
    }

    @GetMapping
    public ResponseEntity<?> GetByName(){
        return null;
    }



}
