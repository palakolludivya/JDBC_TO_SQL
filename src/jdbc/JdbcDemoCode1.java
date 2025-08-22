package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDemoCode1 {
	public static void main(String[] args) throws SQLException {		
		System.out.println("jdbc hacking started");		
		
		// connection oriented
		// jdbc:mysql://localhost:3306/?user=root
	
		Connection connection =  DriverManager.getConnection("jdbc:mysql://localhost:3306/instagramdb","root","root");
		System.out.println("Database Connection Obtained");
		
		// get statement object
		
		Statement statement = connection.createStatement();
			
		statement.execute("create table flm (id int,name varchar(20))");//creating table 
		statement.execute("INSERT INTO flm (id, name)VALUES (1, 'raja'),(2 , 'rani'),(3 , 'queen'),(4, 'prince');"); // inserting data
		statement.execute("delete from flm where id=1 and id =2");//for delete
		statement.execute("drop table flm"); // deleting table
		statement.execute("select * from flm"); // to read the data
		statement.execute("UPDATE flm SET name = 'rani' WHERE id = 3"); // updating the table data
		
		System.out.println("over over");
	}
}

 