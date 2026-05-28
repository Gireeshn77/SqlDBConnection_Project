package mysqlConn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLDMLCommands {

    public static void main(String[] args) throws SQLException {

        //1) Create a connection
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/MOVIES","root","Admin123");

        //2) Create statement/Query
        Statement stmt = con.createStatement();

        String movieString = "INSERT INTO SOUTHMOVIES VALUES('2', 'VIKRAM', 2014, 'Action', 'Telugu', '180', '9.5')";
      
        //String s = "UPDATE STUDENT SET SNAME='DAVID' WHERE SID=103";
       // String s = "DELETE FROM STUDENT WHERE SID=103";

        //3) Execute statement/Query
        stmt.execute(movieString);

        //4) close connection
        con.close();

        System.out.println("Query executed .!");
    }

}