
package com.wipro.cms.service;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

import com.wipro.cms.entity.Appointment;
import com.wipro.cms.entity.Doctor;
import com.wipro.cms.entity.Patient;
import com.wipro.cms.util.AppointmentException;
import com.wipro.cms.util.DoctorNotAvailableException;
import com.wipro.cms.util.InvalidPatientException;
public class Clinicservice {
    private List<Patient> patientList;
    private List<Doctor> doctorList;
    private List<Appointment> apptList;
    public Clinicservice(List<Patient> patients, List<Doctor> doctors, List<Appointment> appointments) {
        this.patientList = patients != null ? patients : new ArrayList<>();
        this.doctorList = doctors != null ? doctors : new ArrayList<>();
        this.apptList = (appointments != null) ? appointments : new ArrayList<>();
    }
    private Patient getPatientById(String pid) {
        if (pid == null) 
        	return null;
        for (Patient p : patientList) {
            if (pid.equals(p.getPatientId())) {
                return p;
            }
        }
        return null;
    }

    private Doctor getDoctorById(String doc) {
        if (doc == null) 
        	return null;
        for (Doctor d : doctorList) {
            if (doc.equals(d.getDoctorId())) {
                return d;
            }
        }
        return null;
    }

    private Appointment lookupAppt(String apptId) {
        if (apptId == null) 
        	return null;
        for (Appointment a : apptList) {
            if (apptId.equals(a.getAppointmentId())) {
                return a;
            }
        }
        return null;
    }

    public boolean validatePatient(String patientId) throws InvalidPatientException {
        Patient p = getPatientById(patientId);
        if (p == null) {
            throw new InvalidPatientException();
        }
        return true;
    }

    public boolean isDoctorFree(String docId, String slot)
            throws DoctorNotAvailableException {

        Doctor doc = getDoctorById(docId);

        if (doc == null) {
          throw new DoctorNotAvailableException();
        }

        if (doc.getBookedSlots() != null && doc.getBookedSlots().contains(slot)) {
            throw new DoctorNotAvailableException();
        }

        return true;
    }

    public Appointment bookAppointment(String patientid, String doctorid, String date, String time) throws Exception {

      
        if (patientid == null || doctorid == null || date == null || time == null) {
            throw new InputMismatchException();
        }

        validatePatient(patientid);
     String slot = date  + time;

        String appid = "patient : 1 " ;
       double fees = 250.0;
        Appointment appt = new Appointment(
                appid,patientid,doctorid,date,time,fees
        );
        Doctor doc = getDoctorById(doctorid);
        if (doc != null) {
            if (doc.getBookedSlots() == null) {
                doc.setBookedSlots(new ArrayList<>());
            }
            doc.getBookedSlots().add(slot);
        }

        apptList.add(appt);
        return appt;
    }

    public void printAppointmentsByPatient(String patientid) {
        if (patientid == null) {
            System.out.println("Patient ID cannot be null.");
            return;
        }
        boolean check = false;
        for (Appointment a : apptList) {
            if (patientid.equals(a.getPatientId())) {
                check = true;
                System.out.println("Appointment ID :" + a.getAppointmentId());
                System.out.println("Doctor ID      : " + a.getDoctorId());
                System.out.println("Date           :" + a.getAppointmentDate());
                System.out.println("Time           : " + a.getAppointmentTime());
                System.out.println("Fees           :" + a.getConsultationFee());
              
            }
        }

        if (!check) {
            System.out.println(patientid);
        }
    }

    public void cancelAppointment(String apptId) throws AppointmentException {
        Appointment target = lookupAppt(apptId);
        if (target == null) {
            throw new AppointmentException();
        }
        String fullSlot = target.getAppointmentDate()  + target.getAppointmentTime();
        Doctor doc = getDoctorById(target.getDoctorId());
        if (doc != null && doc.getBookedSlots() != null) {
            doc.getBookedSlots().remove(fullSlot);
        }

        apptList.remove(target);
    }
}

