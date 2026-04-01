package com.database.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class UpdateData extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            String rno = request.getParameter("rollno");
            if (rno == null || rno.isEmpty()) {
                out.println("Roll number is missing!");
                return;
            }
            int rn = Integer.valueOf(rno);

            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/god?characterEncoding=latin1", "root", "root");

            PreparedStatement st = con.prepareStatement("update mark set name=?, section=?, sub1=?, sub2=?, sub3=?, sub4=?, sub5=?, sub6=?, lab1=?, lab2=? where rollno=?");
            
            st.setString(1, request.getParameter("name"));
            st.setString(2, request.getParameter("section"));
            st.setInt(3, Integer.valueOf(request.getParameter("sub1")));
            st.setInt(4, Integer.valueOf(request.getParameter("sub2")));
            st.setInt(5, Integer.valueOf(request.getParameter("sub3")));
            st.setInt(6, Integer.valueOf(request.getParameter("sub4")));
            st.setInt(7, Integer.valueOf(request.getParameter("sub5")));
            st.setInt(8, Integer.valueOf(request.getParameter("sub6")));
            st.setInt(9, Integer.valueOf(request.getParameter("lab1")));
            st.setInt(10, Integer.valueOf(request.getParameter("lab2")));
            st.setInt(11, rn);
            
            int result = st.executeUpdate();
            
            out.println("<html><body>");
            if(result > 0) {
                out.println("<h3>Successfully Updated record for Roll No: " + rn + "</h3>");
            } else {
                out.println("<h3>No record found with Roll No: " + rn + "</h3>");
            }
            out.println("<br><a href='main.html'>Back to Home</a></body></html>");
            
            st.close();
            con.close();
        } catch(Exception e) { 
            out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            out.close();
        }
    }
}
