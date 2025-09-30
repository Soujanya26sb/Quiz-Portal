package quiz;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class create_db {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz", "root", "");
            Statement stmt = con.createStatement();
            stmt.execute("CREATE DATABASE quiz");
            System.out.println("Database quiz created successfully");

            

        } catch (Exception e) {
            System.out.println("CreateDatabase Class: can't process " + e);
        }
    }
}
