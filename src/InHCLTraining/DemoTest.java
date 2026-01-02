package InHCLTraining;

/*
 * import java.sql.Connection; import java.sql.DriverManager; import
 * java.sql.PreparedStatement; import java.sql.SQLException;
 * 
 * public class DemoTest {
 * 
 * public static void main(String[] args) { Connection con = null;
 * PreparedStatement ps = null; int result = 0;
 * 
 * int id1 = 113; String name1 = "Jalaj dixit"; String geneder1 = "male"; String
 * email1 = "patel@gmail.com"; String branch1 = "CSE"; String clg_name1 =
 * "Technocrats Institute of Technology Excellence";
 * 
 * try {
 * 
 * Class.forName("com.mysql.cj.jdbc.Driver"); } catch(ClassNotFoundException e)
 * { e.printStackTrace(); }
 * System.out.println("Driver class loaded successfully"); try { con =
 * DriverManager.getConnection("jdbc:mysql://localhost:3306/HCL_db","root",
 * "Deepak@3210"); System.out.println("connection success  "); } catch(Exception
 * e) { e.printStackTrace();
 * 
 * } try {
 * 
 * ps = con.prepareStatement(
 * "INSERT INTO mydetails (id, name, gender, email, brach, clg_name) VALUES (?,?,?,?,?,?)"
 * ); ps.setInt(1, id1); ps.setString(2, name1); ps.setString(3, geneder1);
 * ps.setString(4, email1); ps.setString(5, branch1); ps.setString(6,
 * clg_name1); System.out.println("opetation done..!");
 * 
 * }catch(SQLException e) { System.out.println(e);
 * 
 * }
 * 
 * try { result = ps.executeUpdate(); } catch (SQLException e) {
 * 
 * e.printStackTrace(); } if(result>0) { System.out.println("successfully...!");
 * } else { System.out.println("faild please try again...!"); } }
 * 
 * }
 */

// reduce the number of try block ...
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DemoTest {

	public static void main(String[] args) {
 
		
		// ------------Manaual Input---------------------
		/*
		 * int id1 = 1; String name1 = "Amar Nayak"; String gender1 = "male"; String
		 * email1 = "amar@gmail.com"; String branch1 = "CSE"; String clg_name1 =
		 * "Technocrats Institute of Technology Excellence";
		 */
		
		System.out.println("------Take Input From the User----------\n");
           Scanner sc = new Scanner(System.in);		

	        System.out.print("Enter Id: ");
	        int id1 = sc.nextInt();
	        sc.nextLine();
	
	        System.out.print("Enter Name: ");
	        String name1 = sc.nextLine();
	
	        System.out.print("Enter Gender: ");
	        String gender1 = sc.nextLine();
	
	        System.out.print("Enter Email: ");
	        String email1 = sc.nextLine();
	
	        System.out.print("Enter Branch: ");
	        String branch1 = sc.nextLine();
	
	        System.out.print("Enter College Name: ");
	        String clg_name1 = sc.nextLine();

		try {
			// Load Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class loaded successfully...!");

			// Create Connection
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/HCL_db", "root", "Deepak@3210");
			System.out.println("Connection successful");

			
			  // Prepare Statement for Insert
			
  
			// -------------------------INSERT Values on Tables--------------------------------------------
			 System.out.println("\n -------------------INSERT Values on Tables-------------------------------------");
			
			  PreparedStatement insertps = con.prepareStatement(
			  "INSERT INTO mydetails (id, name, gender, email, brach, clg_name) VALUES (?, ?, ?, ?, ?, ?)"
			  );
		 
			insertps.setInt(1, id1);
			insertps.setString(2, name1);
			insertps.setString(3, gender1);
			insertps.setString(4, email1);
			insertps.setString(5, branch1);
			insertps.setString(6, clg_name1);
			int result = insertps.executeUpdate();

			if (result > 0) {
				System.out.println("\n Record inserted successfully");
			} else {
				System.out.println("Insertion failed");
			}

			// I want to fetch data in console then you should go for Fetchps.excuteQuery()
			
			//----------------------Retrive data on databases------------------------
			
			
			System.out.println("\n----------------Retrive data on databases-------------------\n");
			
			PreparedStatement fetchps = con.prepareStatement("select * from mydetails");
			

			ResultSet rs = fetchps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("gender")
						+ " | " + rs.getString("email") + " | " + rs.getString("brach") + " | "
						+ rs.getString("clg_name") + " | ");
			}

			// Close resources
			insertps.close();
			con.close();
			rs.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
