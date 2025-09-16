package javaapplication2;

import java.sql.*;

public class db_connection {

    public void db_connect (String query)
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/qr_db",
                    "ADMIN", "ADAMSON-143")) {
                Statement statement;
                statement = connection.createStatement();
                statement.execute(query);
                //statement.execute("CREATE DATABASE hello_db");
                //Stmt.execute(“CREATE TABLE hello_table (f00 char(31))”);
                statement.close();
                connection.close();
                
            }
        }
        catch (ClassNotFoundException | SQLException exception) {
            System.out.println(exception);
        }
    } // function ends
    
    public void dbUPDATE (String query)
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/qr_db",
                    "ADMIN", "ADAMSON-143")) {
                //Statement statement;
                //statement = connection.createStatement();
                //statement.executeUpdate(String.format("INSERT INTO STUDENTS(Name) VALUE (%s)",query));
                //statement.execute("CREATE DATABASE hello_db");
                //Stmt.execute(“CREATE TABLE hello_table (f00 char(31))”);
                String sql = "INSERT INTO STUDENTS (name) VALUES (?)";
                // Set values for the parameters
                try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                    // Set values for the parameters
                    preparedStatement.setString(1, query);
                    int rowsAffected = preparedStatement.executeUpdate();
                    System.out.println(rowsAffected + " row(s) affected.");
                    //statement.close();
                }
                connection.close();
                
            }
        }
        catch (ClassNotFoundException | SQLException exception) {
            System.out.println(exception);
        }
    }
   
}

