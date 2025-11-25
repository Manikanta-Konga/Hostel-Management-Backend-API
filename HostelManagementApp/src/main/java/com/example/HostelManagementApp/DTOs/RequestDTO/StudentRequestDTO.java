package com.example.HostelManagementApp.DTOs.RequestDTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class StudentRequestDTO {

    @NotNull(message = "To allocate room, admissionId is mandatory")
    private int admissionId;

    @NotNull(message = "Roll No is mandatory")
    private int rollNo;

    @NotBlank(message = "Student name is mandatory")
    private String studentName;

    @NotBlank(message = "Department name is mandatory")
    private String department;

    @NotEmpty
    @Size(max = 10, min = 10, message = "Mobile No must be 10 integers")
    private String mobileNo;

    @NotNull(message = "Without room number allocation is not possible")
    private int roomNo;

//    private LocalDate allocationDate;

    public int getAdmissionId() {
        return admissionId;
    }

    public void setAdmissionId(int admissionId) {
        this.admissionId = admissionId;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }


}
