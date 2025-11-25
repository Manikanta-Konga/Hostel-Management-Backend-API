package com.example.HostelManagementApp.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class Room {

    @Id
    private int roomNo;
    private String roomName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wing_id")
    @JsonIgnore
    private Wing wing;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    public Room() {

    }

    public Room(int roomNo, String roomName, Wing wing, List<Student> students) {
        this.roomNo = roomNo;
        this.roomName = roomName;
        this.wing = wing;
        this.students = students;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public Wing getWing() {
        return wing;
    }

    public void setWing(Wing wing) {
        this.wing = wing;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }


}
