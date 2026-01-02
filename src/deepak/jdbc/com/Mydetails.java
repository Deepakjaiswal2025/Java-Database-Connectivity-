package deepak.jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Mydetails {

	public static void main(String[] args) throws Exception {
		
		int id1  = 69;
		String name1 = "Devendra Kumar Jaiswal";
		String geneder1 = "male";
		int age1 = 23;
		long mobno1 = 995670233;
		String emails = "devendra@gmail.com";
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println(" Driver loaded successfully..!");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/My_db", "root", "Deepak@3210");
		System.out.println("connetion establish successfully!");
		
		PreparedStatement ps = con.prepareStatement("Insert into MyInformation values(?,?,?,?,?,?)");
		ps.setInt(1, id1);
		ps.setString(2, name1);
		ps.setString(3, geneder1);
		ps.setInt(4, age1);
		ps.setLong(5, mobno1);
		ps.setString(6, emails);
		
		int result = ps.executeUpdate();
		
		if(result>0) {
			System.out.println("insert data into to db successfully !");
		}else {
			System.out.println("fialed please try again!");
		}
		
		con.close();

	}

}
