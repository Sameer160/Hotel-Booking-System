package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.model.Hotel;
import com.example.hotelmanagement.service.HotelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @PostMapping
    public String addHotel(@RequestBody Hotel hotel) {
        hotelService.addHotel(hotel);
        return "Hotel added successfully!";
    }

    @GetMapping
    public List<Hotel> getAllHotels() { return hotelService.getAllHotels(); }

    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable int id) { return hotelService.getHotelById(id); }

    @PutMapping("/{id}")
    public String updateHotel(@PathVariable int id, @RequestBody Hotel hotel) {
        hotel.setId(id);
        hotelService.updateHotel(hotel);
        return "Hotel updated successfully!";
    }

    @DeleteMapping("/{id}")
    public String deleteHotel(@PathVariable int id) {
        hotelService.deleteHotel(id);
        return "Hotel deleted successfully!";
    }
}
