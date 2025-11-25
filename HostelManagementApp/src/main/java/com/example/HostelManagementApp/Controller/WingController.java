package com.example.HostelManagementApp.Controller;

import com.example.HostelManagementApp.DTOs.RequestDTO.WingRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.WingResponseDTO;
import com.example.HostelManagementApp.Model.Wing;
import com.example.HostelManagementApp.Service.WingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wing")
public class WingController {

    private final WingService service;

    WingController(WingService service) {
        this.service = service;
    }

    @PostMapping("/wings")
    public ResponseEntity<WingResponseDTO> createWing(@Valid @RequestBody WingRequestDTO wing) {
        return new ResponseEntity<>(service.createWing(wing), HttpStatus.CREATED);
    }

    @GetMapping("/wings/{wingId}")
    public ResponseEntity<WingResponseDTO> getWingById(@PathVariable int wingId) {
        return new ResponseEntity<>(service.getWingById(wingId), HttpStatus.FOUND);
    }

    @GetMapping("/wings/block/{blockId}")
    public ResponseEntity<List<WingResponseDTO>> getWingsByBlockId(@PathVariable int blockId) {
        return new ResponseEntity<>(service.getWingByBlockNo(blockId), HttpStatus.FOUND);
    }


}
