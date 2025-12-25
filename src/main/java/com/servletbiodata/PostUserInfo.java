package com.servletbiodata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import com.google.gson.Gson;
import java.io.IOException;

@WebServlet("/Post/userInfo")
public class PostUserInfo extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		HttpSession session=req.getSession(false);
		String Email=(String)session.getAttribute("Email");
		String Name=req.getParameter("Name");
		String Dob=req.getParameter("Dob");
		String phoneNum=req.getParameter("phoneNum");
		String[] Skills=req.getParameterValues("Skills");
		Gson gson=new Gson();
		String Skill=gson.toJson(Skills);
		String College=req.getParameter("College");
		try(Connection conn=DBConnection.getConnection())
		{
			String sql="insert into userdetails(eMail,Name,Dob,phoneNum,Skills,College) values(?,?,?,?,?,?)";
			try(PreparedStatement state=conn.prepareStatement(sql))
			{
				state.setString(1, Email);
				state.setString(2, Name);
				state.setString(3, Dob);
				state.setString(4, phoneNum);
				state.setString(5, Skill);
				state.setString(6, College);
				state.executeUpdate();
			}
			RequestDispatcher rd=req.getRequestDispatcher("/Get/userInfo");
			rd.forward(req,res);
		} catch (SQLException e) {
			 throw new ServletException(e);
		}
	}
}