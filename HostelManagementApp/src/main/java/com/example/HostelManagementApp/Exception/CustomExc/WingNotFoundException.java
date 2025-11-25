package com.example.HostelManagementApp.Exception.CustomExc;

public class WingNotFoundException extends RuntimeException{

    public WingNotFoundException(String message) {
        super(message);
    }

}
