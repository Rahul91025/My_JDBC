package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student {
	public void createDatabase() {
		
	
	
	
}

	public void creteTable() {
		// TODO Auto-generated method
		
		
	}

	public void createData() {
		// TODO Auto-generated method stub
		try {
	        String url = "jdbc:mysql://localhost:3306/";
	        String db = "rahul";
	        String userName = "root";
	        String password = "gupta321@";
	        Connection conn = DriverManager.getConnection(url+db, userName, password);
	        
	      
	        
	        String query = "INSERT into student (sid,sname,semail)VALUES (?,?,?)";
	        PreparedStatement pstm = conn.prepareStatement(query);
	        pstm.setInt(1, 59);
	        pstm.setString(2,"Sushree");
	        pstm.setString(3,"sanwisangita@gmail.com");
	        
	        pstm.executeUpdate();
	        System.out.println("Data insertrd  Succesfully ");
	        conn.close();

	        // Now you can use 'conn' for database operations

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		
		
	}

	public void readData() {
		// TODO Auto-generated method stub
		try {
	        String url = "jdbc:mysql://localhost:3306/";
	        String db = "rahul";
	        String userName = "root";
	        String password = "gupta321@";
	        Connection conn = DriverManager.getConnection(url+db, userName, password);
	        
	      
	        
	        String query = "select * from student";
	      Statement stm = conn.createStatement();
	        
	        
	        ResultSet rs = stm.executeQuery(query);
	        while(rs.next()) {
	        	System.out.println("sid = "+rs.getInt(1));
	        	System.out.println("sname = "+rs.getString(2));
	        	System.out.println("semail = "+rs.getString(3));
	        	
	        }
	        System.out.println("Read  Succesfully ");
	        conn.close();

	        

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
	}

	public void updateData() {
		// TODO Auto-generated method 
		try {
	        String url = "jdbc:mysql://localhost:3306/";
	        String db = "rahul";
	        String userName = "root";
	        String password = "gupta321@";
	        Connection conn = DriverManager.getConnection(url+db, userName, password);
	        
	      
	        
	        String query = "UPDATE  student set sid=? where sname=?";
	        PreparedStatement pstm = conn.prepareStatement(query);
	        pstm.setInt(1, 12);
	        pstm.setString(2,"Boom");
	       // pstm.setString(3,"Boom@gmail.com");
	        
	        pstm.execute();
	        System.out.println("Data updated  Succesfully ");
	        conn.close();

	        

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
	}
}


