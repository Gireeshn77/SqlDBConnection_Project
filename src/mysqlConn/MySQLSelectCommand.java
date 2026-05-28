package mysqlConn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLSelectCommand {

	public static void main(String[] args) throws SQLException {
		
		//1) Create a connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hr","root","Admin123");

		//2) Create statement/Query
		Statement stmt = con.createStatement();

		String s = "select employee_id,first_name,last_name from employees";

		//3,4) Execute statement/Query & Store data in resultset
		ResultSet rs = stmt.executeQuery(s);

		while(rs.next())
		{
		    int eid = rs.getInt("EMPLOYEE_ID");
		    String fname = rs.getString("FIRST_NAME");
		    String lname = rs.getString("LAST_NAME");

		    System.out.println(eid + " " + fname + " " + lname);
		}

		//5) close connection
		con.close();
		
		System.out.println("Query Executed .!");

	}

}
