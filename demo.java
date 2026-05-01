import java.sql.*;
import java.util.Random;

// ISSUE: Naming convention violation (Should be SonarDemo)
public class sonar_demo { 

    // VULNERABILITY: Hardcoded credentials
    private static final String DB_PASSWORD = "Password123!"; 

    public void processUser(String username, String input) throws SQLException {
        // CODE SMELL: Unused variable
        int timeout = 5000; 

        // BUG: Potential NullPointerException (using input before null check)
        System.out.println("Processing: " + input.toUpperCase());

        if (input == null) {
            return;
        }

        try {
            executeTask();
        } catch (Exception e) {
            // CODE SMELL: Empty catch block (swallowing the exception)
        }
    }

    public void databaseSearch(String userId) throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/mydb", "admin", DB_PASSWORD);
        Statement stmt = conn.createStatement();

        // VULNERABILITY: SQL Injection (Concatenating strings in a query)
        String query = "SELECT * FROM users WHERE id = '" + userId + "'"; 
        ResultSet rs = stmt.executeQuery(query);
    }

    // ISSUE: Naming convention (Method names should be camelCase)
    public int Get_Random_Number() {
        // SECURITY HOTSPOT: Use SecureRandom instead of Random for security-sensitive applications
        Random rand = new Random(); 
        return rand.nextInt();
    }

    public void redundantLogic(boolean condition) {
        // CODE SMELL: Redundant conditional (if true)
        if (true) {
            System.out.println("This is always executed.");
        }

        // CODE SMELL: Dead code (unreachable)
        if (condition) {
            return;
            // System.out.println("This will never run"); 
        }
    }
}

import java.io.*;

public class FileHandler {
    public void readFile(String path) throws IOException {
        // BUG: Resource leak. FileInputStream is never closed.
        // SonarCloud will suggest using try-with-resources.
        FileInputStream fis = new FileInputStream(path);
        int data = fis.read();
        while(data != -1) {
            System.out.print((char) data);
            data = fis.read();
        }
    }
}
