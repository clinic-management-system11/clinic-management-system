package com.wipro.cms.util;

public class InvalidPatientException extends Exception {

    public InvalidPatientException() {
        super();
    }

    @Override
    public String toString() {
        return "InvalidPatientException: Patient ID does not exist.";
    }
}