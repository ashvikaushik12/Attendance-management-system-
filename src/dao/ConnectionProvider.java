package dao;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class ConnectionProvider {
    private static final String DB_NAME = "attendance";
    private static final String DB_URL = "jdbc:mysql://localhost:3309/";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "T@nuj29";

    public static Connection getCon() {
        try {
            Class.forName("com.mysql.jdbc.Driver");

            Connection con = DriverManager.getConnection(DB_URL + "?allowPublicKeyRetrieval=true&useSSL=false", DB_USERNAME, DB_PASSWORD);

            if (!databaseExists(con, DB_NAME)) {
                createDatabase(con, DB_NAME);
            }

            con = DriverManager.getConnection(DB_URL + DB_NAME + "?allowPublicKeyRetrieval=true&useSSL=false", DB_USERNAME, DB_PASSWORD);
            return con;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    private static boolean databaseExists(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SHOW DATABASES LIKE '" + dbName + "'");
        return rs.next();
    }

    private static void createDatabase(Connection con, String dbName) throws Exception {
        Statement stmt = con.createStatement();
        stmt.executeUpdate("CREATE DATABASE " + dbName);
        System.out.println("Database '" + dbName + "' created successfully");
    }
}
