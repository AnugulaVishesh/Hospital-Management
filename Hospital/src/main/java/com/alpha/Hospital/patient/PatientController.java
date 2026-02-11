package com.alpha.Hospital.patient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patients")
public class PatientController {

 @Autowired
 private PatientService service;

 @PostMapping("/add")
 public Patient add(@RequestBody Patient p){
     return service.savePatient(p);
 }

 @GetMapping("/all")
 public List<Patient> all(){
     return service.getAll();
 }
}
