package com.practice.jee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class LoginPage extends HttpServlet {
	Connection con=null;
    PreparedStatement stmt=null;
    ResultSet set=null;
    String url=null;
    String un=null;
    String pwd=url;
    @Override
    public void init(ServletConfig sc) throws ServletException {
        try {
        	
            ServletContext csc = sc.getServletContext();
        	
        	url=csc.getInitParameter("url");
        	un=csc.getInitParameter("username");
        	pwd=csc.getInitParameter("password");
        	
        
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url,un,pwd);
            System.out.println("DB CONNECTION SUCCESS");
        } catch (Exception e) {
            e.printStackTrace();   // ✅ VERY IMPORTANT
            throw new ServletException(e);
        }
    }


    @Override

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        String name=req.getParameter("username");
            String password= req.getParameter("password");
            String query="select * from emp where un=? and pwd=?";
        PrintWriter writer= resp.getWriter();
        try {
        	stmt = con.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, password);
            set = stmt.executeQuery();
            if (set.next()==true)
            {
            	RequestDispatcher rq=req.getRequestDispatcher("/drives");
                rq.forward(req, resp);
            }
            else {
            	RequestDispatcher rq=req.getRequestDispatcher("/invalidlogin.html");
                rq.forward(req, resp);
            }
        	
        }
        	
        
        catch(Exception e) {
        	
        }
    }
}
