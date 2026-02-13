//package database;
//
//public class DBConnection {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
//
//}


package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // 🔹 This is where you write the URL
    private static final String URL = "jdbc:sqlite:installer.db";

    // 🔹 Method to create connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
