package com.JDBC.Transactions;

import java.sql.SQLException;


public class App 
{
    public static void main( String[] args )
    {
//    	OrderMgmt mgmt = new OrderMgmt();//Static class loading 
//    	
//    	try {
//			mgmt.placeOrder();
//		} catch (ClassNotFoundException | SQLException e) {
//		
//			e.printStackTrace();
//		}
    	
    	OrderMangmtPreparedStmt orderMangmtPreparedStmt = new OrderMangmtPreparedStmt();
    	
    	try {
			//orderMangmtPreparedStmt.updatePayment("BLOCKED", 1);
    		orderMangmtPreparedStmt.insertRecords();
		} catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace();
		}
   }
}
