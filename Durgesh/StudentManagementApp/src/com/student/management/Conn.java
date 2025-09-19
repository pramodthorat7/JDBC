package com.student.management;
import module java.sql;

public class Conn  {
    static Connection c;
    public static Connection createC() {
        try {
            // Load the Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create the Connection
             c = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_management", "root", "root");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }
}

