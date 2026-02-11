package com.alpha.Hospital.Billing;
import jakarta.persistence.*;

@Entity
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int patientId;
    private double doctorFee;
    private double medicineFee;
    private double totalAmount;
    private String date;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPatientId() {
		return patientId;
	}
	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}
	public double getDoctorFee() {
		return doctorFee;
	}
	public void setDoctorFee(double doctorFee) {
		this.doctorFee = doctorFee;
	}
	public double getMedicineFee() {
		return medicineFee;
	}
	public void setMedicineFee(double medicineFee) {
		this.medicineFee = medicineFee;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	@Override
	public String toString() {
		return "Bill [id=" + id + ", patientId=" + patientId + ", doctorFee=" + doctorFee + ", medicineFee="
				+ medicineFee + ", totalAmount=" + totalAmount + ", date=" + date + "]";
	}
	public Bill(int id, int patientId, double doctorFee, double medicineFee, double totalAmount, String date) {
		super();
		this.id = id;
		this.patientId = patientId;
		this.doctorFee = doctorFee;
		this.medicineFee = medicineFee;
		this.totalAmount = totalAmount;
		this.date = date;
	}
	public Bill() {
		super();
		// TODO Auto-generated constructor stub
	}
    
     
    
}
