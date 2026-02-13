package Database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE TABLE IF NOT EXISTS test_table (id INTEGER);";
            stmt.execute(sql);
            
            String applicationsTable = """
                    CREATE TABLE IF NOT EXISTS applications (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        app_name TEXT NOT NULL,
                        appid TEXT
                        
                    );
                    """;
            stmt.execute(applicationsTable);

            System.out.println("Database connected and table created!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

