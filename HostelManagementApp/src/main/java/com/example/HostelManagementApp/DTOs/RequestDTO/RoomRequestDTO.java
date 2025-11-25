package com.example.HostelManagementApp.DTOs.RequestDTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoomRequestDTO {

    @NotNull(message = "room no is mandatory")
    private int roomNo;

    @NotEmpty(message = "You didn't enter room name")
    private String roomName;

    @NotNull(message = "Wing is must to insert a room")
    private int wingNo;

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

    public int getWingNo() {
        return wingNo;
    }

    public void setWingNo(int wingNo) {
        this.wingNo = wingNo;
    }
}
