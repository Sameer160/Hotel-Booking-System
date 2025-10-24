package com.example.hotelmanagement.service;

import com.example.hotelmanagement.dao.HotelDAO;
import com.example.hotelmanagement.model.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {
    private final HotelDAO hotelDAO;

    public HotelService(HotelDAO hotelDAO) {
        this.hotelDAO = hotelDAO;
    }

    public void addHotel(Hotel hotel) { hotelDAO.addHotel(hotel); }
    public List<Hotel> getAllHotels() { return hotelDAO.getAllHotels(); }
    public Hotel getHotelById(int id) { return hotelDAO.getHotelById(id); }
    public void updateHotel(Hotel hotel) { hotelDAO.updateHotel(hotel); }
    public void deleteHotel(int id) { hotelDAO.deleteHotel(id); }
}
