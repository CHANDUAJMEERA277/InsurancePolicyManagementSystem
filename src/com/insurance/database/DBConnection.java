package com.insurance.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    public static Connection getConnection() {

        try {

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/insurance_db",
                    "root",
                    "chandu@7750"
            );

            System.out.println("Database Connected");

        } catch (Exception e) {

            System.out.println(e);
        }

        return con;
    }
}