package com.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
import java.util.Iterator;

public class MetaExp {
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/6063jdbc", "root", "Irfan@1234");
		
		Statement stm =conn.createStatement();
		
		
		
		ResultSet resultSet=stm.executeQuery("select * from student");
		ResultSetMetaData data= resultSet.getMetaData();
	
		for(int i=1; i<=data.getColumnCount(); i++) {
			System.out.print(data.getColumnLabel(i)+"\t");
		}
		
		
		
		/*
		 * conn.setAutoCommit(false);
		 * 
		 * stm.executeUpdate("insert into student values(1,'aa',11,11)");
		 * stm.executeUpdate("insert into student values(2,'aa',11,11)");
		 * 
		 * Savepoint sp1= conn.setSavepoint("s1");
		 * 
		 * stm.executeUpdate("insert into student values(3,'aa',11,11)");
		 * stm.executeUpdate("insert into student values(4,'aa',11,11)");
		 * 
		 * Savepoint sp2= conn.setSavepoint("s2");
		 * 
		 * conn.rollback(sp1);
		 * 
		 * conn.commit(); System.out.println("ok  ");
		 */
		
		
		
		
		
		/*
		 * try { stm.addBatch("insert into student values (777, 'aa', 11,11)");
		 * stm.addBatch("insert into student values (666,'aa',11,11)");
		 * 
		 * } catch (Exception e) {
		 * 
		 * conn.rollback();
		 * 
		 * } stm.executeBatch();
		 * 
		 * conn.commit();
		 * 
		 * System.out.println("sucess");
		 * 
		 * 
		 */
	 	
		
		
	}
}
