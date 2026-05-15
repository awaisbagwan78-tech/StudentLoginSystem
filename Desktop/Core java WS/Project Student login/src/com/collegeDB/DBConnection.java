package com.collegeDB;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	static Connection con;

	public static Connection getConnection() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			 con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "AWAIS@05");

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return con;
	}

}
