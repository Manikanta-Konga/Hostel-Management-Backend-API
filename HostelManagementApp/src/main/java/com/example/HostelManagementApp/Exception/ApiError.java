package com.example.HostelManagementApp.Exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ApiError {

    private String exceptionName;
    private String exceptionCause;
    private LocalDateTime timeStampOfException;

    public ApiError(String exceptionName, String exceptionCause) {
        this.exceptionName = exceptionName;
        this.exceptionCause = exceptionCause;
        this.timeStampOfException = LocalDateTime.now();
    }

    public String getExceptionName() {
        return exceptionName;
    }

    public void setExceptionName(String exceptionName) {
        this.exceptionName = exceptionName;
    }

    public String getExceptionCause() {
        return exceptionCause;
    }

    public void setExceptionCause(String exceptionCause) {
        this.exceptionCause = exceptionCause;
    }

    public LocalDateTime getTimeStampOfException() {
        return timeStampOfException;
    }

    public void setTimeStampOfException(LocalDateTime timeStampOfException) {
        this.timeStampOfException = timeStampOfException;
    }

    @Override
    public String toString() {
        return "ApiError{" +
                "exceptionName='" + exceptionName + '\'' +
                ", exceptionCause='" + exceptionCause + '\'' +
                ", timeStampOfException=" + timeStampOfException +
                '}';
    }
}
