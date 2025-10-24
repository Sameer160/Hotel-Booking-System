package com.example.hotelmanagement.dao;

import com.example.hotelmanagement.model.Room;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class RoomDAO {
    private final JdbcTemplate jdbcTemplate;

    public RoomDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addRoom(Room room) {
        String sql = "INSERT INTO room (room_number, type, price, available, hotel_id) VALUES (?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql, room.getRoomNumber(), room.getType(), room.getPrice(), room.isAvailable(), room.getHotelId());
    }

    public List<Room> getAllRooms() {
        String sql = "SELECT * FROM room";
        return jdbcTemplate.query(sql, new RoomRowMapper());
    }

    public List<Room> getRoomsByHotel(int hotelId) {
        String sql = "SELECT * FROM room WHERE hotel_id=?";
        return jdbcTemplate.query(sql, new RoomRowMapper(), hotelId);
    }

    public List<Room> getAvailableRooms() {
        String sql = "SELECT * FROM room WHERE available=true";
        return jdbcTemplate.query(sql, new RoomRowMapper());
    }

    public int updateRoom(Room room) {
        String sql = "UPDATE room SET room_number=?, type=?, price=?, available=?, hotel_id=? WHERE id=?";
        return jdbcTemplate.update(sql, room.getRoomNumber(), room.getType(), room.getPrice(), room.isAvailable(), room.getHotelId(), room.getId());
    }

    public int deleteRoom(int id) {
        String sql = "DELETE FROM room WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }

    private static class RoomRowMapper implements RowMapper<Room> {
        @Override
        public Room mapRow(ResultSet rs, int rowNum) throws SQLException {
            Room room = new Room();
            room.setId(rs.getInt("id"));
            room.setRoomNumber(rs.getString("room_number"));
            room.setType(rs.getString("type"));
            room.setPrice(rs.getDouble("price"));
            room.setAvailable(rs.getBoolean("available"));
            room.setHotelId(rs.getInt("hotel_id"));
            return room;
        }
    }
}
