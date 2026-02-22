package com.phoenix.db.main;

import java.sql.Connection;
import java.sql.SQLException;

import com.phoenix.dbconfing.DBConnection;

public class ConnectionTest {
	
	public static void main(String[] args) {
		Connection con = null;
		try {
			
			con=DBConnection.getDBConnectionivity();
					System.out.println("MySQL Database connection is established");
		}catch(SQLException e) {
		e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			try {
				if(con!=null) {
					con.close();
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		}
	}



