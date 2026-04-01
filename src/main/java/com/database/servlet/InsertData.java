package com.database.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class InsertData extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int rn = Integer.valueOf(request.getParameter("rollno"));
            String name = request.getParameter("name");
            String section = request.getParameter("section");
            int sub1 = Integer.valueOf(request.getParameter("sub1"));
            int sub2 = Integer.valueOf(request.getParameter("sub2"));
            int sub3 = Integer.valueOf(request.getParameter("sub3"));
            int sub4 = Integer.valueOf(request.getParameter("sub4"));
            int sub5 = Integer.valueOf(request.getParameter("sub5"));
            int sub6 = Integer.valueOf(request.getParameter("sub6"));
            int lab1 = Integer.valueOf(request.getParameter("lab1"));
            int lab2 = Integer.valueOf(request.getParameter("lab2"));

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/god?characterEncoding=latin1", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "insert into mark values(?,?,?,?,?,?,?,?,?,?,?)");
            ps.setInt(1, rn);
            ps.setString(2, name);
            ps.setString(3, section);
            ps.setInt(4, sub1);
            ps.setInt(5, sub2);
            ps.setInt(6, sub3);
            ps.setInt(7, sub4);
            ps.setInt(8, sub5);
            ps.setInt(9, sub6);
            ps.setInt(10, lab1);
            ps.setInt(11, lab2);

            int result = ps.executeUpdate();

            out.println("<html><body>");
            if(result > 0)
                out.println("<h3>Record Inserted Successfully!</h3>");
            else
                out.println("<h3>Insert Failed.</h3>");
            out.println("<a href='main.html'>Back to Home</a></body></html>");

            con.close();
        } catch(Exception e) {
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            out.close();
        }
    }
}
