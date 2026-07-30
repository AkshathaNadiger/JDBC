package com.JDBC.Transactions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderMgmt {
	
	public void placeOrder() throws ClassNotFoundException, SQLException {
		
	
	
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/paymentDetails"
				,"root","root");
		try {
		Statement stmt  = connection.createStatement();
		
		connection.setAutoCommit(false);
		
            //create order record with status CREATED
			// Confirm the payment
			// Update the orders tables with PAID
		
		String createOrderSql = "INSERT INTO orders(id,item,status) VALUES(1,'IPHONE18', 'CREATED')";
		
		int records = stmt.executeUpdate(createOrderSql);
		
		if(records>0) {
			System.out.println("Order record created");
		}
		else {
			System.err.println("unable to create record");
		}
		
		String createPaymentSql = "INSERT INTO payment(id,refId,status) VALUES(1,'PR1234', 'INIT')";
		
        records = stmt.executeUpdate(createPaymentSql);
		
		if(records>0) {
			System.out.println("Payment record created");
		}
		else {
			System.err.println("unable to create record");
		}
		
		// user did not have enough balance
		
		String updatePayment = "update payment set status='FAILED' where id=1";
		

		
//		  String name = null;
//		  name.length();
		 

		records = stmt.executeUpdate(updatePayment);
		if (records > 0) {
			System.out.println(" Payment record updated.");
		} else {
			System.err.println(" unable to update payment record");
		}

		System.out.println(" Doing commit...");
		connection.commit();
		}catch(Exception e) {

			System.out.println(" Exception - Doing roll back...");
			connection.rollback();
		}

		
		}
	}