package com.alexanderdoma.thymeleafproject.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connector {

	private final String url = "jdbc:mysql://localhost:3306/MASS_DATABASE";
	private final String user = "root";
	private final String password = "root";
	
	public Connection getConnection() {
		Connection conn = null;
		try {
			conn = DriverManager.getConnection(url, user, password);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
}
