package com.example.HostelManagementApp.DTOs.RequestDTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WingRequestDTO {

    @NotNull(message = "wing no is mandatory")
    private int wingNo;

    @NotBlank(message = "Wing should have a name")
    private String wingName;

    @NotNull(message = "Without block no we can't insert a wing")
    private int blockNo;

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
}
