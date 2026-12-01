package com.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MetaExp {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/6063jdbc", "root", "Irfan@1234");
		
		/*
		 * DatabaseMetaData data= conn.getMetaData();
		 * 
		 * 
		 * System.out.println(data.getDatabaseProductName());
		 * System.out.println(data.getDatabaseProductVersion());
		 * System.out.println(data.getURL()); System.out.println(data.getUserName());
		 * System.out.println(data.getTimeDateFunctions());
		 * 
		 */
		
		
		Statement stm= conn.createStatement();
		
	 	ResultSet rst= stm.executeQuery("select*from student");
	 	
	 	ResultSetMetaData data= rst.getMetaData();
	 	
	 	System.out.println(data.getColumnCount());
	 	System.out.println(data.getColumnLabel(1));
	 	System.out.println(data.getTableName(1));
	 	System.out.println(data.isAutoIncrement(1));
	 	System.out.println(data.isNullable(2));
		
		
		
	}
}
