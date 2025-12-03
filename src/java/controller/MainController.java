package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Admin
 */
public class MainController extends HttpServlet {

    private static String LOGINSERVLET = "ServletLogin";
    private static String ADDNEWINVOICE = "addNewInvoice.jsp";
    private static String ADDNEWINVOICECONTROLLER = "AddnewInvoiceController";
    private static String DELETEINVOICE = "DeleteInvoice";
    private static String UPDATEINVOICE = "updateInvoice.jsp";
    private static String UPDATEINVOICECONTROLLER = "UpdateInvoice";
    private static String LOGOUT = "Logout";
    private static String CANCEL = "search.jsp";
    private static String SEARCHCONTROLLER = "SearchController";
    private static String VIEWDETAILCONTROLLER = "ViewDetailController";
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try ( PrintWriter out = response.getWriter()) {
            String action = request.getParameter("action");
            String url = "";

            if ("Login".equals(action)) {
                url = LOGINSERVLET;
            } else if ("Delete".equals(action)) {
                url = DELETEINVOICE;
            } else if ("Addnew".equals(action)) {
                url = ADDNEWINVOICE;
            } else if ("Save".equals(action)) {
                url = ADDNEWINVOICECONTROLLER;
            } else if ("UpdateInv".equals(action)) {
                url = UPDATEINVOICE;
            } else if ("Update".equals(action)) {
                url = UPDATEINVOICECONTROLLER;
            } else if ("Logout".equals(action)) {
                url = LOGOUT;
            } else if ("Search".equals(action)) {
                url = SEARCHCONTROLLER;
            }else if ("Cancel".equals(action)) {
                url = CANCEL;
            }else if ("ViewDetailInv".equals(action)) {
                url = VIEWDETAILCONTROLLER;
            }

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
        processRequest(request, response);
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
        processRequest(request, response);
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
