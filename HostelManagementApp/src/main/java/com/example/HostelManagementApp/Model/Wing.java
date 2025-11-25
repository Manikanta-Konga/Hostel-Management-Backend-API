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
public class Wing {

        @Id
        private int wingNo;
        private String wingName;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "block_id")
        @JsonIgnore
        private Block block;

        @OneToMany(mappedBy = "wing", cascade = CascadeType.ALL)
        private List<Room> rooms = new ArrayList<>();

        public Wing() {

        }

        public Wing(int wingNo, String wingName, Block block, List<Room> rooms) {
                this.wingNo = wingNo;
                this.wingName = wingName;
                this.block = block;
                this.rooms = rooms;
        }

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

        public Block getBlock() {
                return block;
        }

        public void setBlock(Block block) {
                this.block = block;
        }

        public List<Room> getRooms() {
                return rooms;
        }

        public void setRooms(List<Room> rooms) {
                this.rooms = rooms;
        }
}
