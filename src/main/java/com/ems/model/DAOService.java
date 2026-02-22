package com.ems.model;

import java.sql.ResultSet;

import com.sun.net.httpserver.Authenticator.Result;

public interface DAOService {
	public void connectDB();
	public boolean verifyLogin(String eamil, String password);
	public void saveRegistration(String name, String email , String mobile , String city);
	public ResultSet getRegistrations();
	public void deleteEmployee(String email);


}
