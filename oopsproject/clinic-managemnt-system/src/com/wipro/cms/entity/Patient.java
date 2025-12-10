package com.wipro.cms.entity;

public class Patient {
	private String patientId;
	private String patientName;
	private int age;
	private String contactNumber;
	public Patient(String patientId, String patientName, int age, String contactNumber) {
		
		this.patientId = patientId;
		this.patientName = patientName;
		this.age = age;
		this.contactNumber = contactNumber;
	}
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	

	
}
