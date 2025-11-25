package com.example.HostelManagementApp.Model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Entity
public class Block {

    @Id
    private int blockNo;

    private String blockName;

    @OneToMany(mappedBy = "block", cascade = CascadeType.ALL)
    private List<Wing> wings = new ArrayList<>();

    public Block() {

    }

    public Block(int blockNo, String blockName, List<Wing> wings) {
        this.blockNo = blockNo;
        this.blockName = blockName;
        this.wings = wings;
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

    public List<Wing> getWings() {
        return wings;
    }

    public void setWings(List<Wing> wings) {
        this.wings = wings;
    }

    @Override
    public String toString() {
        return "Block{" +
                "blockNo=" + blockNo +
                ", blockName='" + blockName + '\'' +
                ", wings=" + wings +
                '}';
    }
}
