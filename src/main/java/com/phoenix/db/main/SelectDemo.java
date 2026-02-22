package com.phoenix.db.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.phoenix.dbconfing.DBConnection;

public class SelectDemo {
	public static void main(String[]args) {
		try( Connection con = DBConnection.getDBConnectionivity()
				){
			System.out.println("MySQL database is connected");
			String sql ="SElECT * FROM PRODUCTS";
			Statement stmt = con.createStatement();
			ResultSet rs =stmt.executeQuery(sql);
			while(rs.next()) {
				int productId = rs.getInt(1);
				String name = rs.getString(2);
				String brand = rs.getString(3);
				float price  = rs.getFloat(4);
				System.out.println("Product Id : "+ productId + "\tName: "+name +"\tBrand: "+brand+"\tPrice : "+price);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
