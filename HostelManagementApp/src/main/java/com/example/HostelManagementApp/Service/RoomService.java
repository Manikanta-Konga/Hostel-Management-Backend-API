package com.example.HostelManagementApp.Service;

import com.example.HostelManagementApp.DTOs.RequestDTO.RoomRequestDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.RoomResponseDTO;
import com.example.HostelManagementApp.DTOs.ResponseDTO.StudentResponseDTO;
import com.example.HostelManagementApp.Exception.CustomExc.RoomFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.RoomNotFoundException;
import com.example.HostelManagementApp.Exception.CustomExc.WingFilledException;
import com.example.HostelManagementApp.Exception.CustomExc.WingNotFoundException;
import com.example.HostelManagementApp.Model.Room;
import com.example.HostelManagementApp.Model.Wing;
import com.example.HostelManagementApp.Repository.RoomRepo;
import com.example.HostelManagementApp.Repository.WingRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepo roomRepo;
    private final WingRepo wingRepo;

    RoomService(RoomRepo roomRepo, WingRepo wingRepo) {
        this.roomRepo = roomRepo;
        this.wingRepo = wingRepo;
    }

    public RoomResponseDTO createRoom(RoomRequestDTO req) {
        int wingNo = req.getWingNo();
        Wing wing = wingRepo.findById(wingNo).orElseThrow(() ->
                new WingNotFoundException("Couldn't found wing with specified Wing no"));

        int count = roomRepo.countByWing_WingNo(wingNo);

//        System.out.println("Room count in wing"+wingNo+", block"+wing.getBlock().getBlockNo()+" : "+count);

        if(count > 20) {
            throw new WingFilledException("Can't create more than 20 rooms in a wing");
        }

        Room room = new Room();
        room.setRoomNo(req.getRoomNo());
        room.setRoomName(req.getRoomName());
        room.setWing(wing);

        Room saved = roomRepo.save(room);

        return convertToResponse(saved);
    }

    public RoomResponseDTO convertToResponse(Room room) {
        RoomResponseDTO res = new RoomResponseDTO();

        res.setRoomNo(room.getRoomNo());
        res.setRoomName(room.getRoomName());
        res.setWingNo(room.getWing().getWingNo());

//        List<StudentResponseDTO> studentList = room.getStudents().
//                stream().
//                map(student -> {
//                    StudentResponseDTO resDto = new StudentResponseDTO();
//                    resDto.setRoomNo(student.getRoom().getRoomNo());
//                    resDto.setStudentName(student.getStudentName());
//                    resDto.setDepartment(student.getDepartment());
//                    resDto.setRollNo(student.getRollNo());
//                    resDto.setAllocationDate(student.getAllocationDate());
//                    return resDto;
//                        }
//                ).toList();

        int count = roomRepo.countByWing_WingNo(room.getRoomNo());

        res.setCountOfStudents(count);

        return res;
    }

    public List<RoomResponseDTO> createListOfResDTO(List<Room> rooms) {
        List<RoomResponseDTO> resList = rooms.
                stream().
                map( room -> {
                    RoomResponseDTO res = new RoomResponseDTO();
                    res.setRoomNo(room.getRoomNo());
                    res.setRoomName(room.getRoomName());
                    res.setWingNo(room.getWing().getWingNo());

                    return res;
                }).toList();
        return resList;
    }

    public List<RoomResponseDTO> getRoomByWingNo(int wingNo) {
        List<Room> rooms = roomRepo.getRoomByWing_WingNo(wingNo);
        return createListOfResDTO(rooms);
    }

    public RoomResponseDTO getRoomById(int roomId) {
        Room room = roomRepo.findById(roomId).orElseThrow(
                () -> new RoomNotFoundException("Room with a given no is not present")
        );
        return convertToResponse(room);
    }
}
