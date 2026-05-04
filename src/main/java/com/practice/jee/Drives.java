package com.practice.jee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Drives extends HttpServlet {
	Connection con=null;
    PreparedStatement stmt=null;
    ResultSet set=null;
    String url=null;
    String un=null;
    String pwd=null;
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
        try
        {
        	stmt = con.prepareStatement(query);
            stmt.setString(1, name);
            stmt.setString(2, password);
            set = stmt.executeQuery();
            if (set.next()==true){
                writer.println("<h1>HEY WELCOME "+set.getString(2)+"</h1>");
                String qq="select * from drives";
                
                Statement stmt=con.createStatement();
                ResultSet res1=stmt.executeQuery(qq);
                writer.println("<table border=1\r\n"
                		+ "<tr>\r\n"
                		+ "    <th>Id</th>\r\n"
                		+ "    <th>Cname</th>\r\n"
                		+ "    <th>Clocation</th>\r\n"
                		+ "</tr>\r\n"
                		+ "");
                
                while(res1.next() == true)
                {
                	int id=res1.getInt(1);
                	String cname=res1.getString(2);
                	String cloc=res1.getString(3);
                	
                	writer.println("<tr>\r\n"
                			+ "\r\n"
                			+ "<td>"+id+"</td>\r\n"
                			+ "<td>"+cname+"</td>\r\n"
                			+ "<td>"+cloc+"</td>\r\n"
                			+ "</tr>");
                }
                writer.println("</table>");
                		}
            else{
                RequestDispatcher rq=req.getRequestDispatcher("/invalidlogin.html");
                rq.forward(req, resp);

            }
        }catch(Exception e)
        {
        	
        }
        
    }
        }
   
