package com.servletbiodata;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Post/signUp")
public class PostSignup extends HttpServlet{
	
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		String Email=req.getParameter("Email");
		String passWord=req.getParameter("passWord");
		String confirmPassWord=req.getParameter("ConfirmPassWord");
		if(!passWord.equals(confirmPassWord))
		{
			res.sendError(401, "Mismatch password");
			return;
		}
		try(Connection conn=DBConnection.getConnection())
		{
			String sql1="select emailId from loginPage where emailId=?";
			try(PreparedStatement state=conn.prepareStatement(sql1))
			{
				state.setString(1, Email);
				ResultSet rs=state.executeQuery();
				if(rs.next())
				{
					res.sendError(401,"Email Already Exists!");
					return;
				}
			} catch (SQLException e1) {
				 throw new ServletException(e1);
			}
			String sql2="insert into loginPage(emailId,password) values(?,?)";
			try(PreparedStatement state=conn.prepareStatement(sql2))
			{
				state.setString(1,Email);
				state.setString(2,passWord);
				state.executeUpdate();
			} catch (SQLException e1) {
				 throw new ServletException(e1);
			}
		} catch (SQLException e1) {
			 throw new ServletException(e1);
		}
		HttpSession session=req.getSession();
		session.setAttribute("Email",Email);
		RequestDispatcher rd=req.getRequestDispatcher("/enterDetails.jsp");
		rd.forward(req,res);
	}
}