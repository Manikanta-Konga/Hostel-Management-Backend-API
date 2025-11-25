package com.example.HostelManagementApp.Controller;

import com.example.HostelManagementApp.DTOs.RequestDTO.BlockRequestDto;
import com.example.HostelManagementApp.DTOs.ResponseDTO.BlockResponseDTO;
import com.example.HostelManagementApp.Model.Block;
import com.example.HostelManagementApp.Model.Wing;
import com.example.HostelManagementApp.Service.BlockService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/block")
public class BlockController {

    private final BlockService service;

    BlockController(BlockService service) {
        this.service = service;
    }

    @PostMapping("/blocks")
    public ResponseEntity<BlockResponseDTO> createBlock(@RequestBody BlockRequestDto block) {
        return ResponseEntity.status(400).body(service.createBlock(block));
    }


    @GetMapping("/blocks/{blockId}")
    public ResponseEntity<BlockResponseDTO> getBlock(@PathVariable int blockId) {
        return ResponseEntity.status(200).body(service.getBlockById(blockId));
    }

}
