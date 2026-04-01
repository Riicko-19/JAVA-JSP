package com.database.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DeleteData extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            String rno = request.getParameter("rollno");
            int rn = Integer.valueOf(rno);
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/god?characterEncoding=latin1", "root", "root");

            PreparedStatement ps = con.prepareStatement("delete from mark where rollno=?");
            ps.setInt(1, rn);
            
            int i = ps.executeUpdate();
            
            if(i > 0) {
                out.println("<html><body><h3>Record Deleted Successfully</h3><a href='main.html'>Back to Main</a></body></html>");
            } else {
                out.println("<html><body><h3>No Record Found with Roll No: " + rn + "</h3><a href='main.html'>Back to Main</a></body></html>");
            }
            
            con.close();
        } catch (Exception e2) {
            out.println("Error: " + e2.getMessage());
            e2.printStackTrace();
        } finally {
            out.close();
        }
    }
}
