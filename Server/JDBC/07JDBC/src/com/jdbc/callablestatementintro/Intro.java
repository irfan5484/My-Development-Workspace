package com.jdbc.callablestatementintro;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLType;
import java.sql.Types;

public class Intro {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/6063jdbc", "root", "Irfan@1234");
		
//		CallableStatement callableStatement = conn.prepareCall("{call displaystudents()}");
//		CallableStatement callableStatement = conn.prepareCall("{call displaybyid(?)}");
//		callableStatement.setInt(1, 101);
//		ResultSet res= callableStatement.executeQuery();
		
//		while (res.next()) {
//			System.out.println(res.getInt(1)+": " + res.getString(2)+": " +res.getInt(3)+": "+res.getInt(4));
//			
//		}
//		
//		res.close();
		
//		CallableStatement callableStatement = conn.prepareCall("{call findmaxMarks(?)}");
		
		CallableStatement callableStatement = conn.prepareCall("{call updateMarks(?)}");
		
		callableStatement.setInt(1, 40);
		callableStatement.registerOutParameter(1, Types.INTEGER);
		
		callableStatement.execute();
		
		System.out.println(callableStatement.getInt(1));
		
		
		callableStatement.close();
		conn.close();
		
	}
}
