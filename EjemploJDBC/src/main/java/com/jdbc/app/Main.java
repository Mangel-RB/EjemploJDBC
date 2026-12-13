package com.jdbc.app;

import com.jdbc.dao.ConnectDB;
import com.jdbc.model.Libro;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * @author manana
 **/
public class Main {

    public static void main(String[] args) {
        ConnectDB cdb = new ConnectDB();

        try (Connection conn = cdb.connect()) {
//            cdb.createLibro(conn, 1, 2023, "Learning Java", "O'Reilly");
//            cdb.createPrestamo(conn, 13, "Javier", LocalDate.now().toString(), 0);
//            cdb.readAllLibros(conn).forEach(System.out::println);
            System.out.println(cdb.findLibro(conn,13));
        } catch (SQLException e) {
            System.err.println("Error en la conexión." + e.getMessage());
        }
    }
}
