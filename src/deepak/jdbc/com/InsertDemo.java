package deepak.jdbc.com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/* 
 * stpes to connect Java with Databases ussing JDBC
 * 1.Load and Register Driver 
 *     Class.forName("com.mysql.cj.jdbc.Driver");
 * 2.Create connection
 *     Connection con = DriverManager.getConnection("url","username","password");    
 *  
 * 3. Create Statement
 *      => PreparedStatement ps = con.prepareStatement("sql query);
 * 4. Execute SQL statement
 *    => ps.ExecuteUpdate();
 * 5.process the result
 * 6.Close the connection     
 *         
*/public class InsertDemo {

	public static void main(String[] args) throws Exception {
		
		String name1 = "Priyanka Biswas ";
		String email1 = "priyanka@gmail.com";
		String  gender1 = "female";
		String city1 = "Harda";
		
		
		// step1 : Load and Register Driver 
		 //		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class loaded successfully");
        
		//2.Create connection
		 //Connection con = DriverManager.getConnection("url","username","password");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db", "root","Deepak@3210");
		System.out.println("connection success  ");
		
		//3. Create Statement
		 //    => PreparedStatement ps = con.prepareStatement("sql query");
		
		//PreparedStatement ps = con.prepareStatement("Insert into file values('"+name1+"','"+email1+"','"+gender1+"','"+city1+"')");
		// to avoid confusion by using below.
		PreparedStatement ps = con.prepareStatement("Insert into file values(?, ?, ?, ?)");
		ps.setString(1, name1);
		ps.setString(2, email1);
		ps.setString(3, gender1);
		ps.setString(4, city1);

		//4. Execute SQL statement
		 //    => ps.ExecuteUpdate();
		int i = ps.executeUpdate();
		if(i>0) {
			System.out.println("success...");
		}
		else {
			System.out.println("failed... please check carefully where are mistake ");
		}
		con.close();
		
	}

}
