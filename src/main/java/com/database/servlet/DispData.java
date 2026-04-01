package com.database.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DispData extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            String rno = request.getParameter("rollno");
            if (rno == null || rno.isEmpty()) {
                out.println("Please enter a Roll Number.");
                return;
            }
            int rn = Integer.valueOf(rno);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/god?characterEncoding=latin1", "root", "root");
            
            PreparedStatement ps = con.prepareStatement("select * from mark where rollno=?");
            ps.setInt(1, rn);
            
            ResultSet rs = ps.executeQuery();
            
            out.print("<html><body>");
            out.print("<table width=80% border=1 align='center'>");
            out.print("<caption><h2>Search Result</h2></caption>");

            ResultSetMetaData rsmd = rs.getMetaData();
            int total = rsmd.getColumnCount();
            
            out.print("<tr>");
            for(int i=1; i<=total; i++) {
                out.print("<th>" + rsmd.getColumnName(i) + "</th>");
            }
            out.print("<th>Status</th></tr>");

            if (rs.next()) {
                out.print("<tr><td>"+rs.getInt(1)+"</td><td>"+rs.getString(2)
                +"</td><td>"+rs.getString(3)+"</td><td>"+rs.getInt(4)
                +"</td><td>"+rs.getInt(5)+"</td><td>"+rs.getInt(6)
                +"</td><td>"+rs.getInt(7)+"</td><td>"+rs.getInt(8)
                +"</td><td>"+rs.getInt(9)+"</td><td>"+rs.getInt(10)
                +"</td><td>"+rs.getInt(11)+"</td>");

                if(rs.getInt(4)>=40 && rs.getInt(5)>=40 && rs.getInt(6)>=40 && 
                   rs.getInt(7)>=40 && rs.getInt(8)>=40 && rs.getInt(9)>=40 && 
                   rs.getInt(10)>=40 && rs.getInt(11)>=40) {
                    out.print("<td><b style='color:green'>Pass</b></td></tr>");
                } else {
                    out.print("<td><b style='color:red'>Fail</b></td></tr>");
                }
            } else {
                out.print("<tr><td colspan='"+(total+1)+"' align='center'>No records found for Roll No: "+rn+"</td></tr>");
            }
            
            out.print("</table>");
            out.print("<br><center><a href='main.html'>Back to Home</a></center>");
            out.print("</body></html>");
            
            con.close();
        } catch (Exception e2) {
            e2.printStackTrace();
            out.println("Error: " + e2.getMessage());
        } finally {
            out.close();
        }
    }
}
