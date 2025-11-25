package com.example.HostelManagementApp.Repository;

import com.example.HostelManagementApp.DTOs.ResponseDTO.StudentResponseDTO;
import com.example.HostelManagementApp.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

    Student findByAdmissionId(int student_id);

    int countStudentByRoom_RoomNo(int roomNo);

    List<StudentResponseDTO> getStudentByRoom_RoomNo(int roomNo);

}
