package com.example.HostelManagementApp.DTOs.ResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
public class BlockResponseDTO {

    private int blockNo;

    private String blockName;

    private int noOfWings;

    public BlockResponseDTO() {

    }

    public BlockResponseDTO(int blockNo, String blockName) {
        this.blockNo = blockNo;
        this.blockName = blockName;
    }

    public int getBlockNo() {
        return blockNo;
    }

    public void setBlockNo(int blockNo) {
        this.blockNo = blockNo;
    }

    public String getBlockName() {
        return blockName;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }

    public int getNoOfWings() {
        return noOfWings;
    }

    public void setNoOfWings(int noOfWings) {
        this.noOfWings = noOfWings;
    }
}
