package com.adrian;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import com.adrian.connector.ConexionMysql;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try (Connection conexion = ConexionMysql.conectar()) {
            int opc = -1;
            do {
                System.out.println("MENU\n1.Insertar\n2.Buscar\n3.Eliminar\n4.Actualizar\n0.Salir");
                System.out.println("Ingrese el la opcion del menu: ");
                opc = scanner.nextInt();
                switch (opc) {
                    case 0:
                        System.out.println("Gracias por usar esto!");
                        break;
                    case 2:
                        consultar(
                                conexion.prepareStatement("SELECT id, nombre FROM usuario"));
                        break;
                    case 3:
                        eliminar(
                                conexion.prepareStatement("DELETE FROM usuario WHERE id = ?"),
                                scanner);
                        break;
                    case 4:
                        actualizar(
                                conexion.prepareStatement("UPDATE usuario SET nombre=? WHERE id=?"),
                                scanner);
                        break;
                    case 1:
                        scanner.nextLine(); // ghost
                        insertar(
                                conexion.prepareStatement("INSERT INTO usuario(nombre) VALUES(?)"),
                                scanner);// SQLException
                        break;
                    default:
                        break;
                }
            } while (opc != 0);
        } catch (Exception e) {
            System.out.println("Error, esta mal!");
            e.printStackTrace();
        }
    }

    private static void insertar(PreparedStatement stmt, Scanner scanner) throws SQLException {
        System.out.println("Ingrese el nombre del Usuario: ");
        var nombre = scanner.nextLine();
        stmt.setString(1, nombre);
        var filas = stmt.executeUpdate();
        if (filas > 0) {
            System.out.println("Exitoso!");
        }
    }

    private static void consultar(PreparedStatement stmt) {
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                var id = rs.getInt("id");
                var nombre = rs.getString("nombre");
                System.out.println("|\t" +
                        id +
                        "\t|\t" +
                        nombre);
            }
        } catch (SQLException e) {
            System.out.println("No hay datos disponibles ");
            e.printStackTrace();
        }

    }

    private static void actualizar(PreparedStatement stmt, Scanner scanner) throws SQLException {
        System.out.println("Ingrese el ID a actualizar");
        var id = scanner.nextInt();
        scanner.nextLine(); // ghost
        System.out.println("Ingres el nuevo nombre:");
        var nombreNuevo = scanner.nextLine();
        stmt.setString(1, nombreNuevo);
        stmt.setInt(2, id);
        var filas = stmt.executeUpdate();
        if (filas > 0) {
            System.out.println("Se actualizo correctamente!");
        } else {
            System.out.println("Error al actualuizar");
        }

    }

    private static void eliminar(PreparedStatement stmt, Scanner scanner) throws SQLException {
        System.out.println("Ingrese el ID a eliminar");
        var id = scanner.nextInt();
        //"DELETE FROM usuario WHERE id = ?"
        stmt.setInt(1, id);
        var filas = stmt.executeUpdate();
        if (filas > 0) {
            System.out.println("Se elimino correctamente!");
        } else {
            System.out.println("Error al eliminar");
        }
    }
}