/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.InvoiceDao;
import dto.Invoice;
import dto.InvoiceErr;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
@WebServlet(name = "AddnewInvoiceController", urlPatterns = {"/AddnewInvoiceController"})
public class AddnewInvoiceController extends HttpServlet {

    private static final String SEARCH = "search.jsp";
    private static final String ADDNEWINVOICE = "addNewInvoice.jsp";
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException, ClassNotFoundException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String url = SEARCH;
            boolean check = true;
            InvoiceDao objDao = new InvoiceDao();
            ArrayList<Invoice> listinv;

            HttpSession session = request.getSession();
            String invID = request.getParameter("invID").toUpperCase();
            String invDate = request.getParameter("invDate");
            String customer = request.getParameter("customer");
            String userID = (String) session.getAttribute("USERID");
            InvoiceErr invErr = new InvoiceErr();
            
            //Check lỗi về invID
            if (!invID.matches("^I\\d{5}$")) {
                invErr.setInvIdErr("Wrong format [Ixxxxx]");
                check = false;
            } else if (objDao.CheckDuplicate(invID)) {
                invErr.setInvIdErr("Duplicated InvId : " + invID);
                check = false;
            }
            
            //check lỗi về format của invDate
            if (!invDate.matches("\\d{2}\\/\\d{2}\\/\\d{4}")) {
                invErr.setInvDateErr("Wrong format [dd/MM/yyyy]");
                check = false;
            }
            
            //Check các lỗi về customer
            if (!customer.matches("^[\\p{L}\\s]+")) {
                invErr.setCustomerErr("Customer name can only contain letters and spaces.");
                check = false;
            } else if (customer.length() < 2 || customer.length() > 50) {
                invErr.setCustomerErr("Customer name length must be 2–50 characters.");
                check = false;
            } else if (customer.isEmpty() || customer == null) {
                invErr.setCustomerErr("Customer's name can't be empty");
                check = false;
            }
            
            if (check) {
                Invoice inv = new Invoice(invID, invDate, customer, userID);
                if (objDao.InsertInvoice(inv)) {
                    try {
                        listinv = objDao.getInvoiceList(userID);
                        session.setAttribute("LISTINVOICE", listinv);
                    } catch (SQLException ex) {
                        System.out.println("Error Access DB");
                    }
                }
            } else {
                url = ADDNEWINVOICE;
                session.setAttribute("INV_ERROR", invErr);
            }
            session.setAttribute("INV_ERROR", invErr);
            request.getRequestDispatcher(url).forward(request, response);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(AddnewInvoiceController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AddnewInvoiceController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            processRequest(request, response);
        } catch (SQLException ex) {
            Logger.getLogger(AddnewInvoiceController.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AddnewInvoiceController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
