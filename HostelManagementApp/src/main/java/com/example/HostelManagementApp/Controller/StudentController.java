package com.example.HostelManagementApp.Controller;

import com.example.HostelManagementApp.DTOs.RequestDTO.StudentRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.StudentResponseDTO;
import com.example.HostelManagementApp.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService service;

    StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping("/students")
    public ResponseEntity<StudentResponseDTO> allocateStudent
            (@Valid @RequestBody StudentRequestDTO student) {
        return new ResponseEntity<>(service.createStudent(student), HttpStatus.CREATED);
    }

    @GetMapping("/students/{admissionId}")
    public ResponseEntity<StudentResponseDTO> getStudentById
            (@PathVariable int admissionId) {
        return new ResponseEntity<>(service.getById(admissionId), HttpStatus.OK);
    }

    @GetMapping("/students/room/{roomId}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByRoomId
            (@PathVariable int roomId) {
        return new ResponseEntity<>(service.getStudentByRoomNo(roomId), HttpStatus.FOUND);
    }


}
