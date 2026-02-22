package com.ems.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.sun.net.httpserver.Authenticator.Result;

public class DAOServiceImpl implements DAOService {
	private Connection con;
	private Statement stmtn;
	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_sep_db","root","Ankit@969396");
			stmtn = con.createStatement();
		} catch (Exception e) {
		 e.printStackTrace();
		}
	}

	@Override
	public boolean verifyLogin(String email, String password) {
		try {
			ResultSet result = stmtn.executeQuery("select * from login where email  ='"+email+"' and password = '"+password+"' ");
			return result.next();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public void saveRegistration(String name, String email, String mobile, String city) {
		try {
			 stmtn.executeUpdate("insert into registration values ('"+name+"' , '"+email+"' , '"+mobile+"','"+city+"') ");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ResultSet getRegistrations() {
		try {
			ResultSet result = stmtn.executeQuery("select * from registration");
			return result;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	
	}

	public void deleteEmployee(String email) {
		try {
			stmtn.executeUpdate("Delete from registration where email = '"+email+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateRegistration(String email, String mobile) {
		try {
			stmtn.executeUpdate("Update registration set mobile='"+mobile+"' where email = '"+email+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
