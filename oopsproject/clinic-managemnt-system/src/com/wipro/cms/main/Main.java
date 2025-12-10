package com.wipro.cms.main; 
 
import java.util.ArrayList; 
import com.wipro.cms.entity.*; 
import com.wipro.cms.service.Clinicservice; 
import com.wipro.cms.util.*; 
 
public class Main { 
 
    public static void main(String[] args) { 
 
        ArrayList<Patient> patients = new ArrayList<>(); 
        patients.add(new Patient("P001", "Rohit Mehra", 35, "9876543210")); 
        patients.add(new Patient("P002", "Anjali Rao", 28, "9123456780")); 
 
        ArrayList<Doctor> doctors = new ArrayList<>(); 
        doctors.add(new Doctor("D101", "Dr. Arvind Kumar", "Dermatology")); 
        doctors.add(new Doctor("D102", "Dr. Meera Singhal", "Pediatrics")); 
 
        ArrayList<Appointment> appointments = new ArrayList<>(); 
 
        Clinicservice service = new Clinicservice(patients, doctors, appointments); 
 
        try { 

            Appointment a = service.bookAppointment( 
                "P001", 
                "D101", 
                "2025-01-12", 
                "10:00 AM" 
            ); 
 
            System.out.println("Appointment Booked Successfully!"); 
            System.out.println("Appointment ID: " + a.getAppointmentId()); 
 
            System.out.println("\n--- Patient Appointment History ---"); 
            service.printAppointmentsByPatient("P001"); 
 
            System.out.println("\nNow cancelling appointment..."); 
            service.cancelAppointment(a.getAppointmentId()); 
            System.out.println("Appointment Cancelled Successfully!"); 
 
        } catch (InvalidPatientException ipe) { 
            System.out.println(ipe.toString()); 
        } catch (DoctorNotAvailableException dna) { 
            System.out.println(dna.toString()); 
        } catch (AppointmentException ae) { 
            System.out.println(ae.toString()); 
        } catch (Exception ex) { 
            System.out.println("Unexpected Error: " + ex.toString()); 
        } 
    } 
} 

