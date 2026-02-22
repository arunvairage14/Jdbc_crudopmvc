package com.phoenix.db.main;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.phoenix.dbconfing.DBConnection;

public class DeleteDemo {

	public static void main(String[] args) {
		
		try( Connection con =DBConnection.getDBConnectionivity();) 
		{
			System.err.println("Connected to MySQL..");
			String sql ="DELETE FROM PRODUCT WHERE ID=? ";
			PreparedStatement pstat = con.prepareStatement(sql);
			pstat.setInt(1, 1008);
			int deleteCount = pstat.executeUpdate();
			if(deleteCount>0)
				System.out.println("Record deleted successfully ! .");
			else 
				System.out.println("Sorry! record could not be deleted");
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
