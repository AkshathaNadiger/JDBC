package com.JDBC.sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PaymentService {
	
	public void getAllPayments(String _status) throws SQLException, ClassNotFoundException {
		
		//Step 1: Load the driver class 
		
		Class.forName("com.mysql.cj.jdbc.Driver");  //This Throws checked exception --> class not found 
		
		
		//creating a connection with dataBase
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/paymentDetails"
				,"root","root");
		
		
		//Step 3: create the Statement
		Statement stmt  = connection.createStatement();
		
		String q = null;
		
		if(_status == null) {
			q="select * from payment";
		} else {
			q = "select * from payment where status='" + _status + "'";
			System.out.println(q);
		}
		
		
		//Step 4: execute Query
		ResultSet rs = stmt.executeQuery(q);
		
		while(rs.next()) {
			int id = rs.getInt(1);
			String refId = rs.getString(2);
			String status = rs.getString(3);
			
			System.out.println("ID   :" +id);
			System.out.println("refId   :" +refId);
			System.out.println("status   :" +status);
			System.out.println("------------------------");
		}
		
	}
	
	public void updatePaymentStatus(int _id, String _status) throws SQLException, ClassNotFoundException {
		
		//Step 1: Load the driver class 
		Class.forName("com.mysql.cj.jdbc.Driver");
	
		
		//Step 2: creating a connection with dataBase
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/paymentDetails"
				,"root","root");
		
		
		//Step 3: create the Statement
		Statement stmt  = connection.createStatement();
		
		 String q = "UPDATE payment SET status='" + _status
		            + "' where id = " +_id;

		    System.out.println(q);
		    
		    
		 //Step 4: execute Query
		    int recordsUpdated = stmt.executeUpdate(q);
		    
		    System.out.println("Records updated ..........."+recordsUpdated);

		
	}

}
