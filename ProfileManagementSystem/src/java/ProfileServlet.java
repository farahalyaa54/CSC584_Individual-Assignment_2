/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import com.profile.ProfileDB;
import com.profile.ProfileBean;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author HP
 */
public class ProfileServlet extends HttpServlet {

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
        
        request.setCharacterEncoding("UTF-8");
        
        String action = request.getParameter("action");

        ProfileDB db = new ProfileDB();

        if (action == null || action.equals("insert")) {

            String name = request.getParameter("name");
            String studentId = request.getParameter("studentId");
            String programme = request.getParameter("programme");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("introduction");

            ProfileBean profile = new ProfileBean();

            profile.setStudentID(studentId);
            profile.setName(name);
            profile.setProgramme(programme);
            profile.setEmail(email);
            profile.setHobbies(hobbies);
            profile.setIntroduction(introduction);

            boolean status = db.insertProfile(profile);

            if (status) {
                request.setAttribute("profile", profile);
            } else {
                request.setAttribute("errorMessage",
                        "Failed to save profile. Please try again.");
            }

            request.getRequestDispatcher("profile.jsp").forward(request, response);
            
            
        } else if (action.equals("search")) {

            String keyword = request.getParameter("keyword");

            request.setAttribute("keyword", keyword);
            request.setAttribute("profileList", db.searchProfiles(keyword));

            request.getRequestDispatcher("searchProfiles.jsp").forward(request, response);
            
        } else if (action.equals("edit")) {

            String studentID = request.getParameter("studentID");

            ProfileBean profile = db.getProfileByID(studentID);

            if (profile != null) {
                request.setAttribute("profile", profile);
                request.getRequestDispatcher("updateProfiles.jsp").forward(request, response);
            } else {
                response.sendRedirect("viewProfiles.jsp");
            }
            
        } else if (action.equals("update")) {
            ProfileBean profile = new ProfileBean();
            profile.setStudentID(request.getParameter("studentID"));
            profile.setName(request.getParameter("name"));
            profile.setProgramme(request.getParameter("programme"));
            profile.setEmail(request.getParameter("email"));
            profile.setHobbies(request.getParameter("hobbies"));
            profile.setIntroduction(request.getParameter("introduction"));

            String oldStudentID = request.getParameter("oldStudentID");
            boolean status = db.updateProfile(profile, oldStudentID);

            if (status) {
                response.sendRedirect("viewProfiles.jsp");
            } else {
                request.setAttribute("profile", profile);
                request.setAttribute("oldStudentID", oldStudentID);
                request.setAttribute("errorMessage", "Failed to update profile.");
                request.getRequestDispatcher("updateProfiles.jsp").forward(request, response);
            }
            
        } else if (action.equals("delete")) {

            String studentID = request.getParameter("studentID");

            ProfileBean profile = db.getProfileByID(studentID);

            if (profile != null) {
                request.setAttribute("profile", profile);
                request.getRequestDispatcher("deleteProfiles.jsp").forward(request, response);
            } else {
                response.sendRedirect("viewProfiles.jsp");
            }

        } else if (action.equals("confirmDelete")) {

            String studentID = request.getParameter("studentID");

            db.deleteProfile(studentID);

            response.sendRedirect("viewProfiles.jsp");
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
