package deepak.jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateAndDelete {

	public static void main(String[] args) throws Exception {
		
		String city1 = "Hydrabad";
		String email1 = "deepak@gmail.com";
		
	    Class.forName("com.mysql.cj.jdbc.Driver");
		
		System.out.println("driver loaded successfully..");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","Deepak@3210");
		System.out.println("connection establish successfully..!");
		// for insert values in data base
		//PreparedStatement ps = con.prepareStatement("Insert into file values(?,?,?,?,?)");
		
		// for insert values in data base
		
		PreparedStatement ps = con.prepareStatement("update file set city=? where email = ?");
		ps.setString(1, city1);
		ps.setString(2, email1);
		int i = ps.executeUpdate();
		if(i>0) {
			System.out.println("updated successfully... ");
		}else {
			System.out.println("failed Try again please!...");
		}
		
		con.close();
		
	}

}
