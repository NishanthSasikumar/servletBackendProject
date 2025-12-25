package com.servletbiodata;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.IOException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/Post/Login")
public class PostLogin extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		String Email=req.getParameter("Email");
		String Psd=req.getParameter("psd");
		try(Connection conn=DBConnection.getConnection())
		{
			String sql="select * from loginPage where emailId=?";
			try(PreparedStatement state=conn.prepareStatement(sql))
			{
				state.setString(1,Email);
				ResultSet rs=state.executeQuery();
				if(rs.next())
				{
					String tempEmail=rs.getString("emailId");
					String tempPsd=rs.getString("password");
					if(!tempPsd.equals(Psd))
					{
						res.sendError(401,"Enter a valid password!");
						return;
					}
					
				}
				else
				{
					res.sendError(401,"please Signup first!");
					return;
				}
				HttpSession session = req.getSession();
				session.setAttribute("Email", Email);
			}
			RequestDispatcher rd=req.getRequestDispatcher("/Get/userInfo");
			rd.forward(req,res);
		} catch (SQLException e) {
			 throw new ServletException(e);
		} catch (ServletException e) {
			 throw new ServletException(e);
		}
	}
}