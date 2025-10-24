package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.model.Hotel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class HotelDAO {
    private final JdbcTemplate jdbcTemplate;

    public HotelDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addHotel(Hotel hotel) {
        String sql = "INSERT INTO hotel (name, location, rating) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, hotel.getName(), hotel.getLocation(), hotel.getRating());
    }

    public List<Hotel> getAllHotels() {
        String sql = "SELECT * FROM hotel";
        return jdbcTemplate.query(sql, new HotelRowMapper());
    }

    public Hotel getHotelById(int id) {
        String sql = "SELECT * FROM hotel WHERE id=?";
        return jdbcTemplate.queryForObject(sql, new HotelRowMapper(), id);
    }

    public int updateHotel(Hotel hotel) {
        String sql = "UPDATE hotel SET name=?, location=?, rating=? WHERE id=?";
        return jdbcTemplate.update(sql, hotel.getName(), hotel.getLocation(), hotel.getRating(), hotel.getId());
    }

    public int deleteHotel(int id) {
        String sql = "DELETE FROM hotel WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    private static class HotelRowMapper implements RowMapper<Hotel> {
        @Override
        public Hotel mapRow(ResultSet rs, int rowNum) throws SQLException {
            Hotel hotel = new Hotel();
            hotel.setId(rs.getInt("id"));
            hotel.setName(rs.getString("name"));
            hotel.setLocation(rs.getString("location"));
            hotel.setRating(rs.getInt("rating"));
            return hotel;
        }
    }
}
