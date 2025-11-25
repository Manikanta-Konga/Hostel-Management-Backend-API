package com.example.HostelManagementApp.Exception.CustomExc;

public class StudentAlreadyPresentException extends RuntimeException{

    public StudentAlreadyPresentException(String message) {
        super(message);
    }

}
