package com.example.HostelManagementApp.Service;

import com.example.HostelManagementApp.DTOs.RequestDTO.BlockRequestDto;
import com.example.HostelManagementApp.DTOs.ResponseDTO.BlockResponseDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.WingResponseDTO;
import com.example.HostelManagementApp.Exception.CustomExc.BlockFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.BlockNotFoundException;
import com.example.HostelManagementApp.Model.Block;
import com.example.HostelManagementApp.Model.Wing;
import com.example.HostelManagementApp.Repository.BlockRepo;
import com.example.HostelManagementApp.Repository.WingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.spel.ast.NullLiteral;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlockService {

    private final BlockRepo blockRepo;
    private final WingRepo wingRepo;

    BlockService(BlockRepo blockRepo, WingRepo wingRepo) {
        this.blockRepo = blockRepo;
        this.wingRepo = wingRepo;
    }

    public BlockResponseDTO createBlock(BlockRequestDto block) {
        long count = blockRepo.count();
        if(count >= 3) {
            throw new BlockFilledException("Block is filled");
        }
        Block entity = new Block();
        entity.setBlockNo(block.getBlockNo());
        entity.setBlockName(block.getBlockName());
        Block saved = blockRepo.save(entity);
        return convertToResponse(saved);
    }

    public BlockResponseDTO convertToResponse(Block block) {
        BlockResponseDTO res = new BlockResponseDTO();
        res.setBlockNo(block.getBlockNo());
        res.setBlockName(block.getBlockName());

        int count = wingRepo.countByBlock_BlockNo(block.getBlockNo());
        res.setNoOfWings(count);

//        List<WingResponseDTO> list = block.getWings()
//                .stream()
//                .map( wings -> {
//                    WingResponseDTO wing = new WingResponseDTO();
//                    wing.setWingName(wings.getWingName());
//                    wing.setWingNo(wings.getWingNo());
//                    return wing;
//                })
//                .toList();
//        res.setWings(list);
        return res;
    }

    public BlockResponseDTO getBlockById(int blockId) {
        Block block = blockRepo.findById(blockId).orElseThrow(() ->
                new BlockNotFoundException("There is no block with given blockNo"));

        return convertToResponse(block);
    }
}
