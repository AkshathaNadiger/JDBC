package com.JDBC.Transactions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrderMangmtPreparedStmt {
	
	public void updatePayment(String status, int id) throws ClassNotFoundException, SQLException {

		Class.forName("com.mysql.cj.jdbc.Driver"); //dynamic class loading
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/paymentDetails"
				,"root","root");
		
		String updateQuery = "update payment set status=? where id = ? ";
		
		PreparedStatement ps = connection.prepareStatement(updateQuery);
		//Prepared statement is faster than statement 
		//because it compiles(DataBase compilation) happens only once(will call above Query only once).
		
		ps.setString(1, status); //update payment set status = "Blocked" where id =1;
		ps.setInt(2, id);
		
		int recordsUpdated = ps.executeUpdate();
		if(recordsUpdated>0) {
			System.out.println("Records updated: "+recordsUpdated );
		}
		else {
			System.err.println("Unable to update the records");
		}
	}
	
	
	public void insertRecords() throws ClassNotFoundException, SQLException {
		

		Class.forName("com.mysql.cj.jdbc.Driver"); //dynamic class loading
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/paymentDetails"
				,"root","root");
		
		String insertQuery = "insert into payment(id,refid,status) values(?,?,?)";
		
		PreparedStatement ps = connection.prepareStatement(insertQuery);
		
		connection.setAutoCommit(false);
		
		int batchSize = 10;
		
		for(int i=10;i<100;i++) {
			ps.setInt(1, i);
			ps.setString(2, "REFID"+i);
			ps.setString(3, "INIT");
			ps.addBatch();
		
		
		if(i%batchSize==0) {
			System.out.println("executing insert query.........");
			ps.executeBatch();
			ps.clearBatch();
		}
		}
		
		ps.executeBatch();
		connection.commit();
		
	}

}
