package com.example.HostelManagementApp.Service;

import com.example.HostelManagementApp.DTOs.ResponseDTO.RoomSummaryDTO;
import com.example.HostelManagementApp.DTOs.RequestDTO.WingRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.WingResponseDTO;
import com.example.HostelManagementApp.Exception.CustomExc.BlockFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.WingFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.WingNotFoundException;
import com.example.HostelManagementApp.Model.Block;
import com.example.HostelManagementApp.Model.Wing;
import com.example.HostelManagementApp.Repository.BlockRepo;
import com.example.HostelManagementApp.Repository.WingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WingService {

    private final WingRepo wingRepo;
    private final BlockRepo blockRepo;

    WingService(WingRepo wingRepo, BlockRepo blockRepo) {
        this.wingRepo = wingRepo;
        this.blockRepo = blockRepo;
    }

    public WingResponseDTO createWing(WingRequestDTO req) {

        Block block = blockRepo.findById(req.getBlockNo()).orElseThrow(()
        -> new RuntimeException("Didn't have block with the given block No"));

        int count = wingRepo.countByBlock_BlockNo(req.getBlockNo());

        if(count >= 4) {
            throw new BlockFilledException("Can't have more than 4 wings per block");
        }

        Wing wing = new Wing();
        wing.setWingNo(req.getWingNo());
        wing.setWingName(req.getWingName());
        wing.setBlock(block);

        Wing saved = wingRepo.save(wing);
        wingRepo.flush();

        return convertToResponse(saved);
    }

    public WingResponseDTO convertToResponse(Wing wing) {

        WingResponseDTO res = new WingResponseDTO();

        res.setWingNo(wing.getWingNo());
        res.setWingName(wing.getWingName());
        res.setBlockNo(wing.getBlock().getBlockNo());

        int count = wingRepo.countByBlock_BlockNo(wing.getBlock().getBlockNo());

//        List<RoomSummaryDTO> roomSummary = wing.getRooms()
//                .stream()
//                .map(
//                        room -> {
//                            RoomSummaryDTO sum = new RoomSummaryDTO();
//                            sum.setRoomNo(room.getRoomNo());
//                            sum.setRoomName(room.getRoomName());
//                            return sum;
//                        }
//                ).toList();

        res.setCountOfRooms(count);

        return res;
    }

    public List<WingResponseDTO> covertListOfWingsToResponses(List<Wing> wings) {
        List<WingResponseDTO> listRes = wings
                .stream()
                .map( wing -> {
                    WingResponseDTO res = new WingResponseDTO();
                    res.setWingNo(wing.getWingNo());
                    res.setWingName(wing.getWingName());
                    res.setBlockNo(wing.getBlock().getBlockNo());
                    return res;
                }).toList();
        return listRes;
    }

    public List<WingResponseDTO> getWingByBlockNo(int blockNo) {
        List<Wing> wing = wingRepo.getWingByBlock_BlockNo(blockNo);

        return covertListOfWingsToResponses(wing);
    }

    public WingResponseDTO getWingById(int wingId) {
        Wing wing = wingRepo.findById(wingId).orElseThrow(
                () ->
                        new WingNotFoundException("Wing with given no is not present")
        );

        return convertToResponse(wing);
    }
}
