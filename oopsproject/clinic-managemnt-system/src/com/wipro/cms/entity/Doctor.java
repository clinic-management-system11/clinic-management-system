package com.wipro.cms.entity;
import java.util.ArrayList;

public class Doctor {
	 private String doctorId;
	    private String doctorName;
	    private String specialization;
	    private ArrayList<String> bookedSlots;
	    public Doctor(String doctorId, String doctorName, String specialization) {
	        this.doctorId = doctorId;
	        this.doctorName = doctorName;
	        this.specialization = specialization;
	        this.bookedSlots = new ArrayList<String>(); 
	    }
		public String getDoctorId() {
			return doctorId;
		}
		public void setDoctorId(String doctorId) {
			this.doctorId = doctorId;
		}
		public String getDoctorName() {
			return doctorName;
		}
		public void setDoctorName(String doctorName) {
			this.doctorName = doctorName;
		}
		public String getSpecialization() {
			return specialization;
		}
		public void setSpecialization(String specialization) {
			this.specialization = specialization;
		}
		public ArrayList<String> getBookedSlots() {
			return bookedSlots;
		}
		public void setBookedSlots(ArrayList<String> bookedSlots) {
			this.bookedSlots = bookedSlots;
		}
	    
	    
}
