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
import java.text.ParseException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
@WebServlet(name = "UpdateInvoice", urlPatterns = {"/UpdateInvoice"})
public class UpdateInvoice extends HttpServlet {

    private static final String SEARCH = "search.jsp";
    private static final String UPDATEINVOICE = "updateInvoice.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, ClassNotFoundException, ParseException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            HttpSession session = request.getSession();
            String url = SEARCH;
            boolean check = true;

            String invId = request.getParameter("hinvID");
            String invDate = request.getParameter("invDate");
            String customer = request.getParameter("customer");
            String inputUserID = request.getParameter("userID");
            String currentUserID = (String) session.getAttribute("USERID");
            InvoiceDao objdao = new InvoiceDao();

            InvoiceErr invErr = new InvoiceErr();
            //Check lỗi về cusomter'name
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
            
            //Check lỗi về date
            if (!invDate.matches("\\d{2}\\/\\d{2}\\/\\d{4}")) {
                invErr.setInvDateErr("Wrong format [dd/MM/yyyy]");
                check = false;
            }

            //Check lỗi về userID có trong hệ thông không
            if (objdao.checkUser(inputUserID) != true) {
                invErr.setUserIDErr("User ID does not exist.");
                check = false;
            }
            if (check) {
                Invoice inv = new Invoice(invId, invDate, customer, inputUserID);

                try {
                    if (objdao.UpdateInvoice(inv) == true) {
                        ArrayList<Invoice> listinvoice = objdao.getInvoiceList(currentUserID);
                        session.setAttribute("LISTINVOICE", listinvoice);
                        
                    }
                } catch (SQLException ex) {
                    System.out.println("Error Access Database");
                }
            } else {
                url = UPDATEINVOICE;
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
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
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
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(UpdateInvoice.class.getName()).log(Level.SEVERE, null, ex);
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
