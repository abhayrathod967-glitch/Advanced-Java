package com.Servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    public void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String action = req.getParameter("action");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentapp", 
                "root", 
                "root"
            );

          
            if (action.equals("register")) {

                int id = Integer.parseInt(req.getParameter("student_id"));
                String name = req.getParameter("student_name");
                String mobile = req.getParameter("student_mobile");
                String address = req.getParameter("student_address");
                String password = req.getParameter("password");

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students VALUES (?,?,?,?,?)"
                );

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, mobile);
                ps.setString(4, address);
                ps.setString(5, password);

                ps.executeUpdate();

                res.sendRedirect("login.html");
            }

        
            else if (action.equals("login")) {

                int id = Integer.parseInt(req.getParameter("student_id"));
                String password = req.getParameter("password");

                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM students WHERE student_id=? AND password=?"
                );

                ps.setInt(1, id);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    res.sendRedirect("home.html"); 
                } else {
                    out.println("<h3>Invalid ID or Password</h3>");
                    out.println("<a href='login.html'>Try Again</a>");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error: " + e.getMessage());
        }
    }
}
