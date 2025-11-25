package com.example.HostelManagementApp.DTOs.RequestDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class BlockRequestDto {

    @NotNull(message = "Block no is mandatory")
    private int blockNo;

    @NotBlank(message = "Can't insert a block without name")
    private String blockName;

    public BlockRequestDto() {

    }

    public BlockRequestDto(int blockNo, String blockName) {
        this.blockNo = blockNo;
        this.blockName = blockName;
    }

    public int getBlockNo() {
        return blockNo;
    }

    public String getBlockName() {
        return blockName;
    }

    public void setBlockNo(int blockNo) {
        this.blockNo = blockNo;
    }

    public void setBlockName(String blockName) {
        this.blockName = blockName;
    }
}
