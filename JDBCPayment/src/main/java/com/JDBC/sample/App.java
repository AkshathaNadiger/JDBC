package com.JDBC.sample;

import java.sql.SQLException;

public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException
    {
       PaymentService paymentService = new PaymentService();
      
       
       try {
		paymentService.getAllPayments(null);
		paymentService.updatePaymentStatus(2, "FAILED");
		

	} catch (SQLException e) {
		
		e.printStackTrace();
	}
       
       
    }
}
