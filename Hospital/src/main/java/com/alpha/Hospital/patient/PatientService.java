package com.alpha.Hospital.patient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

 @Autowired
 private PatientRepository repo;

 public Patient savePatient(Patient p){
     return repo.save(p);
 }

 public List<Patient> getAll(){
     return repo.findAll();
 }
}
