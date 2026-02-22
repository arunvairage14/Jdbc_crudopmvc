package com.phoenix.db.main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.phoenix.dbconfing.DBConnection;

public class UpdateDemo {
 public static void main(String[]args) {
	 
	 try( 
			Connection con = DBConnection.getDBConnectionivity();
			 )
	 {
		 String sql = "UPDATE PRODUCTS SET  PRICE =?";
		 PreparedStatement pstat = con.prepareStatement(sql);
		 
		pstat .setFloat(1, 17200.00f);
		pstat.setInt(1, 1008);
		int updateCount =pstat.executeUpdate();
		if(updateCount>0) 
			System.out.println("Record updated successfully!");
			else
				System.out.println("Sorry! record could not be updated");
		
		 
	 }catch(Exception e) {
	 e.printStackTrace();
	 }
 }
}
