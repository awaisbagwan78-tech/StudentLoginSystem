package com.collegeDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginService {

	public void login(User user) throws InvalidAgeException{
		
		try {
		if(user.getAge() < 18) {
			throw new InvalidAgeException("Age must be 18+");
		}
		
		Connection con = DBConnection.getConnection();
		String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, user.getUsername());
		ps.setString(2, user.getPassword());
		
		ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			System.out.println("Login successfull");
		}else {
			System.out.println("Invalid username and password");
		}
		
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}
}
