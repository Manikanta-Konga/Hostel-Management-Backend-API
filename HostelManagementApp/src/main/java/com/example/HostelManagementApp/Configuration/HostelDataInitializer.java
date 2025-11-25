package com.example.HostelManagementApp.Configuration;


import com.example.HostelManagementApp.DTOs.RequestDTO.BlockRequestDto;
import com.example.HostelManagementApp.DTOs.RequestDTO.RoomRequestDTO;
import com.example.HostelManagementApp.DTOs.RequestDTO.WingRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.BlockResponseDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.WingResponseDTO;
import com.example.HostelManagementApp.Model.Block;
import com.example.HostelManagementApp.Repository.BlockRepo;
import com.example.HostelManagementApp.Repository.RoomRepo;
import com.example.HostelManagementApp.Repository.WingRepo;
import com.example.HostelManagementApp.Service.BlockService;
import com.example.HostelManagementApp.Service.RoomService;
import com.example.HostelManagementApp.Service.WingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class HostelDataInitializer implements CommandLineRunner {

    private final BlockService blockService;
    private final WingService wingService;
    private final RoomService roomService;

    @Autowired
    private BlockRepo blockRepo;
    @Autowired
    private WingRepo wingRepo;
    @Autowired
    private RoomRepo roomRepo;

    public HostelDataInitializer
            (BlockService blockService, WingService wingService, RoomService roomService) {
        this.blockService = blockService;
        this.wingService = wingService;
        this.roomService = roomService;
    }

   @Override
   public void run(String... args) throws Exception {
        commonInitializer();
   }

   private void commonInitializer() {
        if(blockRepo.count() == 0) {
            int roomNo = 0;
            int wingNo = 0;
            for (int i = 1; i <= 3; i++) {
                BlockRequestDto block = new BlockRequestDto();
                block.setBlockNo(i);
                block.setBlockName("Block "+i);
                BlockResponseDTO saved = blockService.createBlock(block);

                for(int j = 1; j <= 4; j++) {
                    WingRequestDTO wing = new WingRequestDTO();
                    wing.setWingNo(++wingNo);
                    wing.setWingName("Wing "+j);
                    wing.setBlockNo(saved.getBlockNo());
                    WingResponseDTO savedWing = wingService.createWing(wing);

                    for(int k = 1; k<=20; k++) {
                        RoomRequestDTO room = new RoomRequestDTO();
                        room.setRoomNo(++roomNo);
                        room.setRoomName("Room "+roomNo);
                        room.setWingNo(savedWing.getWingNo());
                        roomService.createRoom(room);
                    }
                }
            }
        }
   }


}
