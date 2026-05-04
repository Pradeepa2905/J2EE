package com.qsp.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



public class Test extends HttpServlet{
	
	
	
//   public void init()
//   {
//    System.out.println("init method");
//    }
	
//	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException,IOException {
		
//		System.out.println("I love servlets");
//		PrintWriter writer=response.getWriter();
//		writer.println("<h1>Response for your request</h1>");

//	}
	
	
	
//	public void destroy()
//	{
//		System.out.println("Destroy");
//	}
	
//	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//	TODO Auto-generated method stub
//	super.doGet(req, resp);
		
//		String name=req.getParameter("name");
//		String age=req.getParameter("age");
//		String sid=req.getParameter("sid");
		
//		System.out.println(req.getParameter(name));
//		System.out.println(req.getParameter(age));
//		System.out.println(req.getParameter(sid));
	
	
//	RequestDispatcher re=req.getRequestDispatcher("staticres.html");
//	re.forward(req,resp);
	
	String name=req.getParameter("name");
	String age=req.getParameter("desig");
	
	
	
    	
    	resp.setContentType("text/html");
    	
    	PrintWriter writer=resp.getWriter();
    	writer.println("<!DOCTYPE html>\r\n"
    			+ "<html>\r\n"
    			+ "<head>\r\n"
    			+ "<meta charset=\"UTF-8\">\r\n"
    			+ "<title>Insert title here</title>\r\n"
    			+ "</head>\r\n"
    			+ "<body>\r\n"
    			+ "<h1>Thank You "+name+"</h1>\r\n"
    			+ "</body>\r\n"
    			+ "</html>");
    	
    	System.out.println(name);
    	System.out.println(age);
    	String[] s=req.getParameterValues("skill");
    	for(String i : s)
    	{
    		System.out.println(i);
    	}
    	
    	
		
	
	}


	
	
}