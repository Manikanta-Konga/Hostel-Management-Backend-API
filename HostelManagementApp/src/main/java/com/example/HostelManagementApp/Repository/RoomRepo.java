package com.example.HostelManagementApp.Repository;

import com.example.HostelManagementApp.Model.Room;
import com.example.HostelManagementApp.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepo extends JpaRepository<Room, Integer> {

    List<Student> findByRoomNo(int roomNo);

    Room getRoomByRoomNo(int roomNo);

    int countByWing_WingNo(int wingNo);

    List<Room> getRoomByWing_WingNo(int wingNo);

}
