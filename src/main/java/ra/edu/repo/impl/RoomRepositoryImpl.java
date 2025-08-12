package ra.edu.repo.impl;


import org.springframework.stereotype.Repository;
import ra.edu.db.DBUtility;
import ra.edu.model.entity.Customer;
import ra.edu.model.entity.Room;
import ra.edu.repo.RoomRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class RoomRepositoryImpl implements RoomRepository {
    @Override
    public List<Room> findAll() {
        List<Room> rooms = new ArrayList<>();
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from rooms");
            rs = pstmt.executeQuery();
            while(rs.next()){
                Room r = new Room();
                r.setId(rs.getInt("id"));
                r.setRoomName(rs.getString("room_name"));
                r.setRoomType(rs.getString("room_type"));
                r.setPrice(rs.getDouble("price"));
                r.setStatus(rs.getString("status"));
                r.setDelete(rs.getBoolean("isDelete"));
                r.setImage(rs.getString("image"));
                rooms.add(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return rooms;
    }

    @Override
    public boolean save(Room room) {
        boolean bl = false;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("insert into rooms(room_name,room_type,status,isDelete,price,image) values (?,?,?,?,?,?)");
            pstmt.setString(1, room.getRoomName());
            pstmt.setString(2, room.getRoomType());
            pstmt.setString(3, room.getStatus());
            pstmt.setBoolean(4, room.getDelete());
            pstmt.setDouble(5, room.getPrice());
            pstmt.setString(6, room.getImage());
            int i = pstmt.executeUpdate();
            if(i>0)
                bl = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return bl;
    }

    @Override
    public boolean update(Room room, Integer roomId) {
        boolean bl = false;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("update rooms set room_name=?,room_type=?,status=?,isDelete=?,price=?,image=? where id=?");
            pstmt.setString(1, room.getRoomName());
            pstmt.setString(2, room.getRoomType());
            pstmt.setString(3, room.getStatus());
            pstmt.setBoolean(4, room.getDelete());
            pstmt.setDouble(5, room.getPrice());
            pstmt.setString(6, room.getImage());
            pstmt.setInt(7, roomId);
            int i = pstmt.executeUpdate();
            if(i>0)
                bl = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return bl;
    }

    @Override
    public boolean deleteById(int id) {
        boolean bl = false;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("delete from where id=?");
            pstmt.setInt(1, id);
            int i = pstmt.executeUpdate();
            if(i>0)
                bl = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return bl;
    }

    @Override
    public Room findById(int id) {
        Room r = null;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from rooms where id=?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if(rs.next()){
                r = new Room();
                r.setId(rs.getInt("id"));
                r.setRoomName(rs.getString("room_name"));
                r.setRoomType(rs.getString("room_type"));
                r.setPrice(rs.getDouble("price"));
                r.setStatus(rs.getString("status"));
                r.setDelete(rs.getBoolean("isDelete"));
                r.setImage(rs.getString("image"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return r;
    }

    @Override
    public boolean checkRoomPlaced(int id) {
        boolean bl = false;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from rooms where id=? and status = 'PLACED'");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if(rs.next()){
                bl = true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return bl;
    }
}
