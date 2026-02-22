package com.phoenix.dbconfing;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getDBConnectionivity()throws Exception {
		
		String jdbcUrl="jdbc:mysql://localhost:3306/mydb";
		String dbUser="root";
		String dbPassword="Arun@035811";
		
		Connection con = DriverManager.getConnection(jdbcUrl, dbUser,dbPassword);
		return con;
	}

}
