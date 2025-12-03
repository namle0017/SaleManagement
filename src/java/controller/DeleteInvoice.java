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
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
@WebServlet(name = "DeleteInvoice", urlPatterns = {"/DeleteInvoice"})
public class DeleteInvoice extends HttpServlet {

    private static final String SEARCH = "search.jsp";

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, ClassNotFoundException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            String url = SEARCH;
            String invId = request.getParameter("invID");
            InvoiceDao objDao = new InvoiceDao();
            HttpSession session = request.getSession();
            String userID = (String) session.getAttribute("USERID");
            boolean check = true;
            List<Invoice> listInvoice;
            InvoiceErr invErr = new InvoiceErr();

            //Check lỗi nếu có detail trong inv
            if (objDao.checkDelete(invId) == true) {
                invErr.setInvDeleteErr("This invoice already has details and cannot be deleted.");
                check = false;
            }
            if (check) {
                if (objDao.DeleteInvoice(invId)) {
                    try {
                        listInvoice = objDao.getInvoiceList(userID);
                        session.setAttribute("LISTINVOICE", listInvoice);
                        
                    } catch (SQLException ex) {
                        System.out.println("Error Access Database");
                    }
                }
            }else{
                url = SEARCH;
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
            Logger.getLogger(DeleteInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(DeleteInvoice.class.getName()).log(Level.SEVERE, null, ex);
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
            Logger.getLogger(DeleteInvoice.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(DeleteInvoice.class.getName()).log(Level.SEVERE, null, ex);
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
