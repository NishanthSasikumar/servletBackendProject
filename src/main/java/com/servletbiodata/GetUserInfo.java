package com.servletbiodata;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;

import com.google.gson.Gson;
import java.io.IOException;


@WebServlet("/Get/userInfo")
public class GetUserInfo extends HttpServlet{
	
	public void	 doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		try(Connection conn=DBConnection.getConnection())
		{
			HttpSession session=req.getSession(false);
			String Email=(String) session.getAttribute("Email");
			String sql="select * from userdetails where eMail= ?";
			try(PreparedStatement state=conn.prepareStatement(sql))
			{
				state.setString(1, Email);
				ResultSet rs=state.executeQuery();
				if(rs.next())
				{
					String Name=rs.getString("Name");
					String Dob=rs.getString("Dob");
					String phoneNum=rs.getString("phoneNum");
					String Skills=rs.getString("Skills");
					Gson gson=new Gson();
					String skillsArray[]=gson.fromJson(Skills,String[].class);
					String College=rs.getString("college");
					req.setAttribute("Name",Name);
					req.setAttribute("Dob",Dob);
					req.setAttribute("phoneNum",phoneNum);
					req.setAttribute("Skills",skillsArray);
					req.setAttribute("College",College);
				}
				else
				{
					res.sendError(404, "User not found");
					  return;
				}
				RequestDispatcher rd=req.getRequestDispatcher("/displayDetails.jsp");
				rd.forward(req,res);
			} catch (SQLException e) {
				 throw new ServletException(e);
			}
		} catch (SQLException e1) {
			 throw new ServletException(e1);
		}
		
	}
	
}