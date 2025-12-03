/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Invoice;
import dto.InvoiceDetailDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 *
 * @author Admin
 */
public class InvoiceDetailDAO {
    public ArrayList<InvoiceDetailDTO> getDetailList(String invID) throws SQLException, ClassNotFoundException{
        ArrayList<InvoiceDetailDTO> getList=new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        InvoiceDetailDTO invDetail= null;
        
        String proID, quantity, price;
        try{
            conn = utils.util.createConnection();
            pstmt = conn.prepareStatement("select * from tblInv_Detail where invID =? ");
            pstmt.setString(1,invID);
            rs=pstmt.executeQuery();
            
        while (rs.next()) {
                invID = rs.getString("invID");
                proID = rs.getString("proID");
                quantity = rs.getString("quantity");
                price = rs.getString("price");

                invDetail = new InvoiceDetailDTO(invID, proID, quantity, price);
                getList.add(invDetail);
            }

        } catch (SQLException ex) {
            System.out.println("Error access database");
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (pstmt != null) {
                pstmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return getList;
    }
}
