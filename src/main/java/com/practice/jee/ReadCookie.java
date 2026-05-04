package com.practice.jee;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/ReadCookie")
public class ReadCookie extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
	    PrintWriter writer = response.getWriter();
	    
		Cookie[] cookies = request.getCookies();
		for(int i=0;i<cookies.length;i++)
		{
			String name=cookies[i].getName();
			String val=cookies[i].getValue();
			
			writer.print("<h1>"+name+"</h1>");
			writer.print("<h1>"+val+"</h1>");
		}
		
	}

	

}
