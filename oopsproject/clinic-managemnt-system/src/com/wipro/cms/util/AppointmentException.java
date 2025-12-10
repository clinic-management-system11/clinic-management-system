package com.wipro.cms.util;

public class AppointmentException extends Exception {

    public AppointmentException() {
        super();
    }

   
    public String toString() {
        return "AppointmentException: Invalid appointment operation.";
    }
}
