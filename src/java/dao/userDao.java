/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import utils.util;

/**
 *
 * @author Admin
 */
public class userDao {
    public User checkLogin(String userId, String password) throws ClassNotFoundException, SQLException{
        Connection conn = null;
        PreparedStatement psmt = null;
        ResultSet rs = null;
        
        User user = null;
        String userID;
        String fullName;
        String pass;
        String roleID;
        
        try{
            conn = util.createConnection();
            psmt = conn.prepareStatement("select * from tblUsers where userId=? and password=?");
            psmt.setString(1,userId);
            psmt.setString(2,password);
            rs = psmt.executeQuery();
            if(rs.next()){
                userId = rs.getString("userID");
                fullName = rs.getString("fullName");
                pass = rs.getString("password");
                roleID = rs.getString("roleID");
                
                user = new User(userId, fullName, password, roleID);
            }
        }catch (SQLException ex) {
            System.out.println("Error access database");
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (psmt != null) {
                psmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return user;
    }
}
