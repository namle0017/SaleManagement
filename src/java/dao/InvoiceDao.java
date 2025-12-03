/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dto.Invoice;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import utils.util;

/**
 *
 * @author Admin
 */
public class InvoiceDao {

    private static final String DATE_FORMAT_DDMMYYYY = "dd/MM/yyyy";
    private static final String DATE_FORMAT_YYYYMMDD = "yyyy/MM/dd";

    public ArrayList<Invoice> getInvoiceList(String userID) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        Invoice inv = null;
        ArrayList<Invoice> invlist = new ArrayList<>();

        String invID, invDate, customer, userId;

        try {
            conn = util.createConnection();
            pstmt = conn.prepareStatement("select * from tblInvoices where userID=?");
            pstmt.setString(1, userID);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                invID = rs.getString("invID");
                invDate = formatDate(rs.getString("invDate"));
                customer = rs.getString("customer");
                userId = rs.getString("userID");

                inv = new Invoice(invID, invDate, customer, userId);
                invlist.add(inv);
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
        return invlist;
    }

    public boolean DeleteInvoice(String invID) throws ClassNotFoundException, SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        boolean check = false;
        try {
            conn = util.createConnection();
            pstmt = conn.prepareStatement("delete from tblInvoices where invid=? ");
            pstmt.setString(1, invID);
            int value = pstmt.executeUpdate();
            if (value > 0) {
                check = true;
            }

            pstmt.close();
            conn.close();

        } catch (SQLException ex) {
            System.out.println("Error connect DB");
        }

        return check;
    }

    public boolean UpdateInvoice(Invoice inv) throws SQLException, ClassNotFoundException {
        boolean check = false;
        Connection conn = null;
        PreparedStatement pstmt = null;
        String invDateFormatted = formatDateToSave(inv.getInvDate());
        try {
            conn = utils.util.createConnection();
            pstmt = conn.prepareStatement("update tblInvoices set invDate=?,customer=?,userID=? where invid=? ");
            pstmt.setString(1, invDateFormatted);
            pstmt.setString(2, inv.getCustomer());
            pstmt.setString(3, inv.getUserID());
            pstmt.setString(4, inv.getInvID());
            int value = pstmt.executeUpdate();
            if (value > 0) {
                check = true;
            }
            pstmt.close();
            conn.close();

        } catch (SQLException ex) {
            System.out.println("Error connect DB");
        }
        return check;
    }

    public boolean InsertInvoice(Invoice inv) throws SQLException, ClassNotFoundException {
        boolean check = false;
        Connection conn = null;
        PreparedStatement pstmt = null;
        String invDateFormatted = formatDateToSave(inv.getInvDate());
        try {
            conn = util.createConnection();
            pstmt = conn.prepareStatement("insert into tblInvoices(invID,invDate,customer,userID) values(?,?,?,?) ");
            pstmt.setString(1, inv.getInvID());
            pstmt.setString(2, invDateFormatted);
            pstmt.setString(3, inv.getCustomer());
            pstmt.setString(4, inv.getUserID());

            int value = pstmt.executeUpdate();
            if (value > 0) {
                check = true;
            }
            pstmt.close();
            conn.close();

        } catch (SQLException ex) {
            System.out.println("Error connect DB");
        }
        return check;
    }

    public boolean CheckDuplicate(String invID) throws SQLException {
        boolean check = false;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = util.createConnection();
            pstmt = conn.prepareStatement("select * from tblInvoices where invid=? ");
            pstmt.setString(1, invID);

            rs = pstmt.executeQuery();
            if (rs.next()) {
                check = true;
            }
            pstmt.close();
            conn.close();

        } catch (ClassNotFoundException ex) {
            System.out.println("Error connect DB");
        }
        return check;
    }

    public ArrayList<Invoice> getInvoiceSearchList(String searchValue, String userIDlogin) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        Invoice inv = null;
        ArrayList<Invoice> invlist = new ArrayList<>();

        String invID, invDate, customer, userId;

        try {
            conn = util.createConnection();
            pstmt = conn.prepareStatement("select * from tblInvoices where customer like ? and userID like ?");
            pstmt.setString(1, "%" + searchValue + "%");
            pstmt.setString(2, "%" + userIDlogin + "%");
            rs = pstmt.executeQuery();

            while (rs.next()) {
                invID = rs.getString("invID");
                invDate = formatDate(rs.getString("invDate"));
                customer = rs.getString("customer");
                userId = rs.getString("userID");

                inv = new Invoice(invID, invDate, customer, userId);
                invlist.add(inv);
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
        return invlist;
    }

    public long totalPrice(ArrayList<Invoice> invList) throws ClassNotFoundException, SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        long result = 0;
        ResultSet rs = null;

        try {

            conn = util.createConnection();
            pstmt = conn.prepareStatement("select sum(quantity* price) as total_Amount\n"
                    + "from tblInv_Detail where invID like ? ");
            for (Invoice invoice : invList) {
                pstmt.setString(1, "%" + invoice.getInvID() + "%");
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    result += rs.getLong("total_Amount");
                }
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

        return result;
    }

    public String formatDate(String invDate) {
        LocalDate date = LocalDate.parse(invDate);
        String formatInvDate = date.format(DateTimeFormatter.ofPattern(DATE_FORMAT_DDMMYYYY));

        return formatInvDate;
    }

    public String formatDateToSave(String invDate) {
        DateTimeFormatter oldFormatter = DateTimeFormatter.ofPattern(DATE_FORMAT_DDMMYYYY);
        DateTimeFormatter newFormatter = DateTimeFormatter.ofPattern(DATE_FORMAT_YYYYMMDD);

        LocalDate date = LocalDate.parse(invDate, oldFormatter);
        String dateFormatted = date.format(newFormatter);
        return dateFormatted;
    }

    public boolean checkDelete(String invID) throws ClassNotFoundException, SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        boolean check = false;

        try {

            conn = util.createConnection();
            pstmt = conn.prepareStatement("select invID from tblInv_Detail where invID=? ");
            pstmt.setString(1, invID);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                check = true;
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

        return check;
    }
    
    public boolean checkUser(String userID) throws ClassNotFoundException, SQLException{
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        boolean check = false;
        try{
            conn = util.createConnection();
            pstmt = conn.prepareStatement("select userID from tblUsers where userID=? ");
            pstmt.setString(1, userID);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                check = true;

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

        return check;
    }
}
