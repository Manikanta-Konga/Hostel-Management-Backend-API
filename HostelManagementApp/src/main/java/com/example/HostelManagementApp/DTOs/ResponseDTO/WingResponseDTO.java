package com.example.HostelManagementApp.DTOs.ResponseDTO;

import com.example.HostelManagementApp.Model.Room;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WingResponseDTO {

    private int wingNo;

    private String wingName;

    private int blockNo;

    private int countOfRooms;

    public int getWingNo() {
        return wingNo;
    }

    public void setWingNo(int wingNo) {
        this.wingNo = wingNo;
    }

    public String getWingName() {
        return wingName;
    }

    public void setWingName(String wingName) {
        this.wingName = wingName;
    }

    public int getBlockNo() {
        return blockNo;
    }

    public void setBlockNo(int blockNo) {
        this.blockNo = blockNo;
    }

    public int getCountOfRooms() {
        return countOfRooms;
    }

    public void setCountOfRooms(int countOfRooms) {
        this.countOfRooms = countOfRooms;
    }
}
