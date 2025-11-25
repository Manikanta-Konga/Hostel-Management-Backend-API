package com.example.HostelManagementApp.Controller;

import com.example.HostelManagementApp.DTOs.RequestDTO.RoomRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.RoomResponseDTO;
import com.example.HostelManagementApp.Model.Room;
import com.example.HostelManagementApp.Service.RoomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room")
public class RoomController {

    private final RoomService service;

    RoomController(RoomService service) {
        this.service = service;
    }

    @PostMapping("/rooms")
    public ResponseEntity<RoomResponseDTO> createRoom(@Valid @RequestBody RoomRequestDTO room) {
        return new ResponseEntity<>(service.createRoom(room), HttpStatus.CREATED);
    }

    @GetMapping("/rooms/wing/{wingId}")
    public ResponseEntity<List<RoomResponseDTO>> getRoomsByWingId(@PathVariable int wingId) {
        return new ResponseEntity<>(service.getRoomByWingNo(wingId), HttpStatus.FOUND);
    }

    @GetMapping("/rooms/{roomId}")
    public ResponseEntity<RoomResponseDTO> getRoomById(@PathVariable int roomId) {
        return new ResponseEntity<>(service.getRoomById(roomId), HttpStatus.FOUND);
    }

}
