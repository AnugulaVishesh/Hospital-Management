package com.alpha.Hospital.patient;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patient {
	@Id
	private int patientid;
	private String Name;
	private int Age;
	private String Gender;
	public int getPatientid() {
		return patientid;
	}
	public void setPatientid(int patientid) {
		this.patientid = patientid;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		Gender = gender;
	}
	@Override
	public String toString() {
		return "Patient [patientid=" + patientid + ", Name=" + Name + ", Age=" + Age + ", Gender=" + Gender + "]";
	}
	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Patient(int patientid, String name, int age, String gender) {
		super();
		this.patientid = patientid;
		Name = name;
		Age = age;
		Gender = gender;
	}
	

}
