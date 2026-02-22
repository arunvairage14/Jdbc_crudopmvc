package com.phoenix.db.main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.phoenix.dbconfing.DBConnection;

public class InsertDemo {

	public static void main(String[] args) {
		try(Connection con = DBConnection.getDBConnectionivity();){
			System.out.println("Connected to MySQL..");
			String sql ="INSERT INTO PRODUCT VALUES(?,?,?,?)";
			PreparedStatement pstat = con.prepareStatement(sql);
			pstat.setInt(1, 1008);
			pstat.setString(2, "Music System");
			pstat.setString(3, "JBL");
			pstat.setFloat(4, 15000.00f);
			
			int updateCount = pstat.executeUpdate();
			if(updateCount>0)
				System.out.println("New record is added succesfully !");
			else
				System.out.println("Record could not be addes");
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
