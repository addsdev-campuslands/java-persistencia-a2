package com.adrian.connector;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionMysql {
    private static final String URL = "jdbc:mysql://localhost:3307/persistencia";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static Connection conectar() {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion exitosa ✨");
        } catch (Exception e) {
            System.out.println("Hubo un error al conectar con MYSQL 🐬");
            e.printStackTrace();
        }

        return connection;
    }
}
