package com.wipro.hotel.util;
import java.sql.*;
public class DBUtil {
  private static final String url="jdbc:oracle:thin:@localhost:1521:xe";
  private static final String name="system";
  private static final String password="admin";
   public static Connection getConnection() {
	   Connection con=null;
	   try {
		   Class.forName("oracle.jdbc.OracleDriver");
		   con=DriverManager.getConnection(url,name,password);
		   System.out.println("Connection created successfully");  
	   }
	   catch(ClassNotFoundException e) {
		   System.out.println("Connection failed:"+e.getMessage());
	   }
	   catch(SQLException e) {
		   System.out.println("Connection failed:"+e.getMessage());
	   }
	   return con;	   
   }
}
