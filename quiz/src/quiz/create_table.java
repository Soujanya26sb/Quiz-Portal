package quiz;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class create_table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        try
        {
        	Class.forName("com.mysql.jdbc.Driver");
        	System.out.println("driver loadder");
        	Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz","root","");
        	System.out.println("connection succesfully");
        	Statement stmt=con.createStatement();
        	//stmt.execute("create database Project");
        	String query="create table student(name varchar(20),email varchar(30),gender varchar(10),mobile varchar(40),address varchar(30),userID varchar(20),password varchar(15),score INT NOT NULL,reg_date TIMESTAMP)";
        	stmt.execute(query);
        	System.out.println("Table created");
        	
        }
        catch(Exception e)
        {
        	System.out.println("can not process:"+e);
        }
	}

}