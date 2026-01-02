package deepak.jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteDemo {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		String email1 = "deepak@gmail.com";
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("driver loaded successfully!");
		Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/my_db","root","Deepak@3210");
		System.out.println("connection establish successfully!");
		PreparedStatement ps = con.prepareStatement("delete from MyInformation where email =?");
		ps.setString(1, email1);
		int i = ps.executeUpdate();
		
		if(i>0) {
			System.out.println("deleted data successfully!");
		}else {
			System.out.println("failed please try again....!");
		}
		con.close();


	}

}
