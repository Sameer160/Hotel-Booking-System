package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.model.Room;
import com.example.hotelmanagement.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) { this.roomService = roomService; }

    @PostMapping
    public String addRoom(@RequestBody Room room) {
        roomService.addRoom(room);
        return "Room added successfully!";
    }

    @GetMapping
    public List<Room> getAllRooms() { return roomService.getAllRooms(); }

    @GetMapping("/available")
    public List<Room> getAvailableRooms() { return roomService.getAvailableRooms(); }

    @GetMapping("/hotel/{hotelId}")
    public List<Room> getRoomsByHotel(@PathVariable int hotelId) { return roomService.getRoomsByHotel(hotelId); }

    @PutMapping("/{id}")
    public String updateRoom(@PathVariable int id, @RequestBody Room room) {
        room.setId(id);
        roomService.updateRoom(room);
        return "Room updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable int id) {
        roomService.deleteRoom(id);
        return "Room deleted successfully!";
    }
}
