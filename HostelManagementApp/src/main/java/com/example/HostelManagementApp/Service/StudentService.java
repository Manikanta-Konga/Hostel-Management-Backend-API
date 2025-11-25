package com.example.HostelManagementApp.Service;

import com.example.HostelManagementApp.DTOs.RequestDTO.StudentRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.StudentResponseDTO;
import com.example.HostelManagementApp.Exception.CustomExc.RoomFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.StudentNotFoundException;
import com.example.HostelManagementApp.Model.Room;
import com.example.HostelManagementApp.Model.Student;
import com.example.HostelManagementApp.Repository.RoomRepo;
import com.example.HostelManagementApp.Repository.StudentRepo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepo studentRepo;
    private final RoomRepo roomRepo;

    StudentService(StudentRepo studentRepo, RoomRepo roomRepo) {
        this.studentRepo = studentRepo;
        this.roomRepo = roomRepo;
    }

    public StudentResponseDTO createStudent(StudentRequestDTO req) {

        Room room = roomRepo.getRoomByRoomNo(req.getRoomNo());
        int count = studentRepo.countStudentByRoom_RoomNo(room.getRoomNo());
        if(count >= 4) {
            throw new RoomFilledException("Can't allocate more than 4 students in a single room");
        }
        Student student = new Student();
        student.setStudentName(req.getStudentName());
        student.setAdmissionId(req.getAdmissionId());
        student.setRollNo(req.getRollNo());
        student.setDepartment(req.getDepartment());
        student.setRoom(room);
        student.setMobileNo(req.getMobileNo());
        student.setAllocationDate(LocalDate.now());

        Student saved = studentRepo.save(student);
        return createResponse(saved);
    }

    private StudentResponseDTO createResponse(Student student) {
        StudentResponseDTO res = new StudentResponseDTO();
        res.setStudentName(student.getStudentName());
        res.setRollNo(student.getRollNo());
        res.setDepartment(student.getDepartment());
        res.setRoomNo(student.getRoom().getRoomNo());
        res.setAllocationDate(student.getAllocationDate());

        return res;
    }

    public List<StudentResponseDTO> getStudentByRoomNo(int roomNo) {
        return studentRepo.getStudentByRoom_RoomNo(roomNo);
    }

    public StudentResponseDTO getById(int admissionId) {

        return createResponse(studentRepo.findById(admissionId).orElseThrow(() ->
                new StudentNotFoundException("No Student is found with given admissionId")));

    }
}
