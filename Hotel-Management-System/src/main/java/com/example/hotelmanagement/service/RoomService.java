package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dao.RoomDAO;
import com.example.hotelmanagement.model.Room;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {
    private final RoomDAO roomDAO;

    public RoomService(RoomDAO roomDAO) { this.roomDAO = roomDAO; }

    public void addRoom(Room room) { roomDAO.addRoom(room); }
    public List<Room> getAllRooms() { return roomDAO.getAllRooms(); }
    public List<Room> getRoomsByHotel(int hotelId) { return roomDAO.getRoomsByHotel(hotelId); }
    public List<Room> getAvailableRooms() { return roomDAO.getAvailableRooms(); }
    public void updateRoom(Room room) { roomDAO.updateRoom(room); }
    public void deleteRoom(int id) { roomDAO.deleteRoom(id); }
}
