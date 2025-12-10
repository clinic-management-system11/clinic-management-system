package com.wipro.cms.util;

public class DoctorNotAvailableException extends Exception {

    public DoctorNotAvailableException() {
        super();
    }

    @Override
    public String toString() {
        return "DoctorNotAvailableException: Doctor is not available at the requested time.";
    }
}