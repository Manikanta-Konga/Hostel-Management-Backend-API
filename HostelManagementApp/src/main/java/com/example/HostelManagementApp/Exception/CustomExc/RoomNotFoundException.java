package com.example.HostelManagementApp.Exception.CustomExc;

public class RoomNotFoundException extends RuntimeException{

    public RoomNotFoundException(String message) {
        super(message);
    }

}
