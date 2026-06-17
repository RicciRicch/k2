/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.troskoviapp.troskovi.app.servlet;

import com.troskoviapp.troskovi.app.domain.Trosak;
import com.troskoviapp.troskovi.app.service.TrosakService;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.ApplicationContext;

/**
 *
 * @author ThinkPad
 */
@WebServlet(name = "ObrisiServlet", urlPatterns = {"/troskovi/obrisi"})
public class ObrisiServlet extends HttpServlet {

    private TrosakService trosakService;

    @Override
    public void init() throws ServletException {
        ApplicationContext ctx = (ApplicationContext) getServletContext().getAttribute("springContext");
        trosakService = ctx.getBean(TrosakService.class);
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ObrisiServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ObrisiServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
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
    //GET /troskovi/obrisi?id=1 --> prikazi stranicu sa potvrdom brisanja tog troska sa id = 1
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        String korisnik = (String) session.getAttribute("korisnik");

        Long id = Long.parseLong(request.getParameter("id"));
        Trosak trosak = trosakService.getTrosak(korisnik, id);

        //ako trosak ne postoji -> nazad na listu
        if (trosak == null) {
            response.sendRedirect(request.getContextPath() + "/troskovi");
            return;
        }

        //stavljamo trosak u request da JSP moze da prikaze detalje
        request.setAttribute("trosak", trosak);
        request.getRequestDispatcher("/WEB-INF/views/obrisi.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    
    //POST /troskovi/obrisi -> korisnik potvrdio brisanje, stvarno obrisi
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        String korisnik = (String) session.getAttribute("korisnik");

        Long id = Long.parseLong(request.getParameter("id"));
        trosakService.deleteTrosak(korisnik, id);

        response.sendRedirect(request.getContextPath() + "/troskovi");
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
