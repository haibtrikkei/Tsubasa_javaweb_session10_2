package ra.edu.repo.impl;

import org.springframework.stereotype.Repository;
import ra.edu.db.DBUtility;
import ra.edu.model.dto.LoginDTO;
import ra.edu.model.entity.Customer;
import ra.edu.repo.CustomerRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository {
    @Override
    public boolean registerCustomer(Customer customer){
        boolean result = false;
        Connection con;
        PreparedStatement pstmt;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("insert into customers(full_name,phone_number,email,password,address,role) values (?,?,?,?,?,?)");
            pstmt.setString(1, customer.getFullName());
            pstmt.setString(2, customer.getPhoneNumber());
            pstmt.setString(3, customer.getEmail());
            pstmt.setString(4, customer.getPassword());
            pstmt.setString(5, customer.getAddress());
            pstmt.setString(6, customer.getRole());
            int i = pstmt.executeUpdate();
            if(i>0)
                result = true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return result;
    }

    @Override
    public Customer loginCustomer(LoginDTO loginDTO) {
        Customer c = null;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from customers where email=? and password=?");
            pstmt.setString(1, loginDTO.getEmail());
            pstmt.setString(2, loginDTO.getPassword());
            rs = pstmt.executeQuery();
            if(rs.next()){
                c = new  Customer();
                c.setFullName(rs.getString("full_name"));
                c.setPhoneNumber(rs.getString("phone_number"));
                c.setEmail(rs.getString("email"));
                c.setAddress(rs.getString("address"));
                c.setRole(rs.getString("role"));
                c.setId(rs.getInt("id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return c;
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from customers");
            rs = pstmt.executeQuery();
            while(rs.next()){
                Customer c = new  Customer();
                c.setFullName(rs.getString("full_name"));
                c.setPhoneNumber(rs.getString("phone_number"));
                c.setEmail(rs.getString("email"));
                c.setAddress(rs.getString("address"));
                c.setRole(rs.getString("role"));
                c.setId(rs.getInt("id"));
                list.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DBUtility.closeConnection(con);
        }
        return list;
    }

    @Override
    public boolean emailExist(String email) {
        boolean bl = false;
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        con = DBUtility.openConnection();
        try {
            pstmt = con.prepareStatement("select * from customers where email=?");
            pstmt.setString(1, email);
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
